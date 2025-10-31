/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.util.Date;
import java.util.logging.Level;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import javax.ws.rs.core.UriInfo;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.enums.OrigenSolicitudEnum;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.interfaces.solicitud.model.Solicitud;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEstadoSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.MclcOrigenSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudEndpointException;
import mx.gob.imss.dpes.solicitudBack.model.DiaInhabilRequest;
import mx.gob.imss.dpes.solicitudBack.model.PrestamoRequest;
import mx.gob.imss.dpes.solicitudBack.rules.RN012Rules;
import mx.gob.imss.dpes.solicitudBack.rules.RN012Rules.Output;
import mx.gob.imss.dpes.solicitudBack.service.CalculaVigenciaService;
import mx.gob.imss.dpes.solicitudBack.service.Prestamo2Service;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoNotificacionService;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoRecuperacionService;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoService;
import mx.gob.imss.dpes.solicitudBack.service.Prestamo_2Service;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudPersistenceBajaPromotorService;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudPersistenceService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author eduardo.loyo
 */
@ApplicationScoped
@Path("/solicitud")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudEndPoint extends BaseGUIEndPoint<McltSolicitud, McltSolicitud, McltSolicitud> {

    @Context
    private UriInfo uriInfo;

    @Inject
    private SolicitudPersistenceService service;
    @Inject
    private PrestamoService prestamo;
    @Inject
    private Prestamo2Service prestamo2;
    @Inject
    private Prestamo_2Service prestamo_2;
    @Inject
    private CalculaVigenciaService vigenciaService;

    @Inject
    private SolicitudPersistenceBajaPromotorService servicePerBajPro;
    @Inject
    private PrestamoNotificacionService prestamoNot;
    
    @Inject
    private PrestamoRecuperacionService recuperacionService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response create(McltSolicitud solicitud) throws BusinessException {
        log.info(">>>> solicitudBack SolicitudEndPoint.create solicitud=" + solicitud);
        if (solicitud.getCveOrigenSolicitud() != null) {
            if (solicitud.getCveOrigenSolicitud().getId() != null) {
                if (solicitud.getCveOrigenSolicitud().getId() == 4) {
                    Message<McltSolicitud> execute
                            = service.execute(new Message<>(solicitud));
                    return toResponse(execute);
                }
            }
        }

        MclcOrigenSolicitud or = new MclcOrigenSolicitud();
        or.setId(OrigenSolicitudEnum.SIMULACION.getId());
        solicitud.setCveOrigenSolicitud(or);

        MclcEstadoSolicitud edo = new MclcEstadoSolicitud();
        edo.setId(20L); //  SE ASIGNA COMO ERROR POR SERVICIOS ANTES DE TERMINAR EL PROCESO DE SIMULACIÓN

        solicitud.setCveEstadoSolicitud(edo);
        Message<McltSolicitud> execute
                = service.execute(new Message<>(solicitud));

        return toResponse(execute);

    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/actualizafoliocontrol")
    public Response updateFolioNumero(Solicitud solicitud) {
        try {
            if (solicitud.getId() != null) {
                RN012Rules r = new RN012Rules();
                Output o = r.apply(new RN012Rules().new Input(solicitud));
                McltSolicitud sEntity = service.findOne(solicitud.getId());
                sEntity.setNumFolioSolicitud(o.getSolicitud());
                DiaInhabilRequest inhabilRequest = new DiaInhabilRequest();
                inhabilRequest.setFecInicio(sEntity.getAltaRegistro());
                log.log(Level.INFO, "Fecha de inicio {0}", sEntity.getAltaRegistro());
                Date fechaVigencia = vigenciaService.calculaVigencia(inhabilRequest).getFecVigencia();
                log.info(">>>> solicitudBack updateFolioNumero(actualiza fechaVigencia)=" + fechaVigencia);
                sEntity.setFecVigenciaFolio(fechaVigencia);

                Message<McltSolicitud> execute
                        = service.execute(new Message<>(sEntity));
                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/actualiza-fechavigencia")
    public Response updateFechaVigencia(Solicitud solicitud) {
        try {
            if (solicitud.getId() != null) {

                McltSolicitud sEntity = service.findOne(solicitud.getId());
                Date fecInicio = sEntity.getAltaRegistro();
                log.log(Level.INFO, ">>>updateFechaVigencia fecInicio=" + sEntity.getAltaRegistro());
                Date fechaVigencia = vigenciaService.calculaMaxVigenciaEstados(solicitud);
                log.info(">>>> solicitudBack updateFolioNumero(actualiza fechaVigencia)=" + fechaVigencia);
                sEntity.setFecVigenciaFolio(fechaVigencia);
                Message<McltSolicitud> execute
                        = service.execute(new Message<>(sEntity));
                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/actualiza")
    public Response updateSolicitud(Solicitud solicitud) {
        try {
            if (solicitud.getId() != null) {
                McltSolicitud sEntity = service.findOne(solicitud.getId());
                sEntity.setIndSIPREStatus(Long.valueOf(solicitud.getIndSIPREStatus()));
                sEntity.setFecSIPREModifica(solicitud.getFecSIPREModifica());
                McltSolicitud update
                        = service.update(sEntity);
                return toResponse(new Message<>(update));
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    /**
     * devuelve entidad con folio formado ya para inserción
     *
     * @param solicitud
     * @param numero consecutivo mas entidad
     * @return entidad con folio persistido
     */
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/actualizaestado")
    public Response updateEstado(Solicitud solicitud) {
        log.log(Level.INFO, ">>>SolicitudBack actualizaestado updateEstado 1.1: {0}", solicitud.getId());
        log.log(Level.INFO, ">>>SolicitudBack actualizaestado updateEstado 1.2: {0}", solicitud.getEstadoSolicitud());
        log.log(Level.INFO, ">>>SolicitudBack actualizaestado updateEstado 1.3: {0}", solicitud.getCveEstadoSolicitud());

        try {
            if (solicitud.getId() != null) {

                McltSolicitud sEntity = service.findOne(solicitud.getId());
                log.log(Level.INFO, ">>>SolicitudBack actualizaestado updateEstado 3: {0}", sEntity);
                if (solicitud.getCveEstadoSolicitud()==null) {
                    sEntity.getCveEstadoSolicitud().setId(solicitud.getEstadoSolicitud().toValue());
                } else {
                    sEntity.getCveEstadoSolicitud().setId(solicitud.getCveEstadoSolicitud().getId());
                }
                log.log(Level.INFO, ">>>SolicitudBack actualizaestado updateEstado 3.1: {0}", sEntity);

                Message<McltSolicitud> execute
                        = service.execute(new Message<>(sEntity));

                log.log(Level.INFO, ">>>SolicitudBack actualizaestado updateEstado 4: {0}", execute.getPayload());

                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/actualizaEstadoPreSISTRAP")
    public Response updateEstadoPreSISTRAP(Solicitud solicitud) {
        try {
            if (solicitud.getId() != null && solicitud.getCveEstadoSolicitud().getId() != null ) {
            	McltSolicitud sEntity = service.findOne(solicitud.getId());
            	
            	sEntity.setIndSIPREStatus(Long.valueOf(solicitud.getIndSIPREStatus()));
                sEntity.setFecSIPREModifica(solicitud.getFecSIPREModifica());
                sEntity.getCveEstadoSolicitud().setId(solicitud.getCveEstadoSolicitud().getId());
                sEntity.setActualizacionRegistro(new Date());
                
                Message<McltSolicitud> execute
                        = service.cambioEstadoPreSIPRE(new Message<>(sEntity));
                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response update(McltSolicitud solicitud) {
        try {
            if (solicitud.getId() != null) {

                Message<McltSolicitud> execute
                        = service.execute(new Message<>(solicitud));
                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSolicitud(@PathParam("id") Long id) {
        try {
            log.log(Level.INFO, ">>>solicitudBack SolicitudEndPoint.getSolicitud id= {0}", id);
            return Response.ok(uriInfo.getAbsolutePath()).entity(service.findOne(id)).build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.status(Status.NOT_FOUND).build();
        }

    }

    @POST
    @Path("/prestamo")
    public Response getPrestamo(PrestamoRequest request) throws BusinessException {
        Message<McltSolicitud> execute
                = prestamo.execute(new Message<>(request));
        return toResponse(execute);
    }

    @POST
    @Path("/prestamo2")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrestamo2(PrestamoRequest request) throws BusinessException {
        Message<McltPrestamo> execute
                = prestamo2.execute(new Message<>(request));
        log.log(Level.INFO, ">>>solicitudBack|SolicitudEndPoint|getPrestamo2 {0}", execute);
        return toResponse(execute);
    }

    @PUT
    @Path("/actualizaAsignarPromotor")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateAsignarPromotor(Solicitud solicitud) {
        try {
            if (solicitud.getId() != null) {
                McltSolicitud sEntity = service.findOne(solicitud.getId());
                sEntity.setCvePromotor(solicitud.getCvePromotor());
                sEntity.getCveEstadoSolicitud().setId(1L);
                Message<McltSolicitud> execute
                        = service.execute(new Message<>(sEntity));
                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    @POST
    @Path("/actualizarSolicitudAsignarPromotor")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateSolicitudAsignarPromotor(Solicitud solicitud) {
        try {
            servicePerBajPro.execute(solicitud);
            return Response.accepted().build();
        } catch (BusinessException e) {
            log.log(Level.SEVERE, null, e);
            return Response.serverError().build();
        }
    }

    @POST
    @Path("/notificacion")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSolicitudNotificacion(PrestamoRequest request) throws BusinessException {
        return Response.ok(service.consultaSolicitudNotificacion(request.getFolio(), request.getEntidadFinanciera())).build();
    }

    @GET
    @Path("/prestamoNotificacion/{cveSolicitud}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrestamoNotificacion(@PathParam("cveSolicitud") Long cvePrestamo) throws BusinessException {
        return Response.ok(prestamoNot.getPrestamoNotificacion(cvePrestamo)).build();
    }

    @GET
    @Path("/consultarByCveNotificacion/{cveNotificacion}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultarByCveNotificacion(@PathParam("cveNotificacion") Long cveNotificacion) throws BusinessException {
        return Response.ok(service.consultarByCveNotificacion(cveNotificacion)).build();
    }

    @GET
    @Path("/consultarPrestamosByCveNotificacion/{cveNotificacion}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultarPrestamosByCveNotificacion(@PathParam("cveNotificacion") Long cveNotificacion) throws BusinessException {
        return Response.ok(prestamo_2.consultaPrestamo(cveNotificacion)).build();
    }
    
    @GET
    @Path("/consultaPendienteCep")
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaPendienteCep() {
        try {
            return Response.ok(service.consultaPendienteCep()).build();
        } catch (BusinessException be) {
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION, be,null));
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR SolicitudEndPoint.consultaPendienteCep()", e);
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION,
                new SolicitudEndpointException(SolicitudEndpointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                null));
        }
    }
    
    @POST
    @Path("/actualizaRecuperacion")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizaRecuperacion (Solicitud solicitud){
        
    return Response.ok(recuperacionService.actualizaRecuperacion(solicitud.getId(), solicitud.getPersona(), solicitud.getNss())).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/reinstalacion")
    public Response reinstalacion(McltSolicitud solicitud) {
        try {
            Message<McltSolicitud> execute =
                service.execute(new Message<>(solicitud));
            return toResponse(execute);
        } catch(Exception e) {
            log.log(Level.SEVERE, "ERROR SolicitudEndPoint.reinstalacion - [" + solicitud + "]", e);
        }

        return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION,
            new SolicitudEndpointException(SolicitudEndpointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),null));
    }

}
