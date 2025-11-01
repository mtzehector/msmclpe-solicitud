/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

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
import mx.gob.imss.dpes.interfaces.solicitud.model.Solicitud;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEstadoSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.MclcOrigenSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.model.DiaInhabilRequest;
import mx.gob.imss.dpes.solicitudBack.model.PrestamoRequest;
import mx.gob.imss.dpes.solicitudBack.rules.RN012Rules;
import mx.gob.imss.dpes.solicitudBack.rules.RN012Rules.Input;
import mx.gob.imss.dpes.solicitudBack.rules.RN012Rules.Output;
import mx.gob.imss.dpes.solicitudBack.service.CalculaVigenciaService;
import mx.gob.imss.dpes.solicitudBack.service.Prestamo2Service;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoService;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudPersistenceService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author eduardo.loyo
 */
@ApplicationScoped
@Path("/solicitud2")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudCapacidadEndPoint extends BaseGUIEndPoint<McltSolicitud, McltSolicitud, McltSolicitud> {

    @Context
    private UriInfo uriInfo;

    @Inject
    private SolicitudPersistenceService service;
    @Inject
    private PrestamoService prestamo;
    @Inject
    private Prestamo2Service prestamo2;

    @Inject
    private CalculaVigenciaService vigenciaService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response create(McltSolicitud solicitud) throws BusinessException {
        log.info("ERPE  entra solicitudendpoint capacidad " + solicitud);
        MclcOrigenSolicitud or = new MclcOrigenSolicitud();
        or.setId(OrigenSolicitudEnum.CARTA_CAPACIDAD_CREDITO.getId());
        solicitud.setCveOrigenSolicitud(or);
        
        MclcEstadoSolicitud edo = new MclcEstadoSolicitud();
        edo.setId(1L);
        solicitud.setCveEstadoSolicitud(edo);

        log.info("ERPE  create solicitudendpoint " + solicitud);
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
                sEntity.setFecVigenciaFolio(vigenciaService.calculaVigencia(inhabilRequest).getFecVigencia());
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
        try {
            if (solicitud.getId() != null) {
                McltSolicitud sEntity = service.findOne(solicitud.getId());
                sEntity.getCveEstadoSolicitud().setId(solicitud.getEstadoSolicitud().getTipo());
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
    public Response getSolicitud(@PathParam("id") Long id) {
        try {
            log.log(Level.INFO, "BACK SIMULACION STEP 1: {0}", id);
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
        return toResponse(execute);
    }
}
