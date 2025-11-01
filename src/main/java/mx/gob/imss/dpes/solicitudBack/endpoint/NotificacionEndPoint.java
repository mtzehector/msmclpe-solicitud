/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.util.List;
import java.util.logging.Level;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.common.notificacion.model.NotificacionConsultaRequest;
import mx.gob.imss.dpes.common.notificacion.model.NotificacionHome;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacionDocumento;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacionPrestamo;
import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltNotificacion_2;
import mx.gob.imss.dpes.solicitudBack.service.CreateNotificacionDocumentoService;
import mx.gob.imss.dpes.solicitudBack.service.CreateNotificacionPrestamoService;
import mx.gob.imss.dpes.solicitudBack.service.CreateNotificacionService;
import mx.gob.imss.dpes.solicitudBack.service.CreateNotificacion_2Service;
import mx.gob.imss.dpes.solicitudBack.service.NotificacionConsultaService;
import mx.gob.imss.dpes.solicitudBack.service.NotificacionHomeService;
import org.springframework.data.domain.Page;

/**
 *
 * @author eduardo.loyo
 */
@ApplicationScoped
@Path("/notificacion")
public class NotificacionEndPoint extends BaseGUIEndPoint<BaseModel, BaseModel, BaseModel> {

    @Inject
    private CreateNotificacionService service;

    @Inject
    private CreateNotificacion_2Service service_2;
    
    @Inject
    private CreateNotificacionPrestamoService notPrestService;

    @Inject
    private CreateNotificacionDocumentoService notDocService;

    @Inject
    private NotificacionHomeService notificacionService;
    
    @Inject
    private NotificacionConsultaService notificacionConsultaService;
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(McltNotificacion request) throws BusinessException {
        log.log(Level.INFO, ">>>SolicitudBack|NotificacionEndPoint|create: {0}", request);      
        Message<McltNotificacion> response
                = service.execute(new Message<>(request));
        return toResponse(response);
    }

    @GET
    @Path("/consultaUltimoFolio")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFolioNotificacion() throws BusinessException {
        Message<McltNotificacion> response = service.getFolioNotificacion();
        return toResponse(response);
    }

    @POST
    @Path("/prestamo/guardar")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createNotificacionPrestamo(McltNotificacionPrestamo request) throws BusinessException {
        Message<McltNotificacionPrestamo> response
                = notPrestService.execute(new Message<>(request));
        return toResponse(response);
    }

    @POST
    @Path("/documento/guardar")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createNotificacionDocumento(McltNotificacionDocumento request) throws BusinessException {
        Message<McltNotificacionDocumento> response
                = notDocService.execute(new Message<>(request));
        return toResponse(response);
    }

    @POST
    @Path("/consulta/contadorHome")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacionesHome(NotificacionHome request) throws BusinessException {
        log.log(Level.INFO, ">>>SolicitudBack|NotificacionEndPoint|getNotificacionesHome: {0}", request);
        Message<NotificacionHome> execute
                = notificacionService.getNotificacionHome(request);
        return toResponse(execute);
    }
    
    @POST
    @Path("/consulta")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacion(PageRequestModel<NotificacionConsultaRequest> model)throws BusinessException {
        log.log(Level.INFO, ">>>SolicitudBack|NotificacionEndPoint|getNotificacion: {0}", model);      
        Page<McltNotificacion> obtenerNotificaciones = notificacionConsultaService.obtenerNotificaciones(model);
         if (!obtenerNotificaciones.getContent().isEmpty()) {
             log.log(Level.INFO, ">>>SolicitudBack|NotificacionEndPoint|getNotificacion Out:");      
             return Response.ok(obtenerNotificaciones).build();
         }
        throw new AlternateFlowException();
    }
    
    @GET
    @Path("/{cveNotificacion}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacionByCve(@PathParam("cveNotificacion") Long cveNotificacion) throws BusinessException {

        Message<McltNotificacion_2> n = service_2.getFolioNotificacionByCve(cveNotificacion);

        return Response.ok(n.getPayload()).build();
    }
    
    @GET
    @Path("/consultaPorFolioYEF/{numFolioPrestamo}/{cveEntidadFinanciera}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacionByFolioAndEF(@PathParam("numFolioPrestamo") String numFolioPrestamo, @PathParam("cveEntidadFinanciera") Long cveEntidadFinanciera) throws BusinessException {
       List<McltNotificacion> notList = service.getNotificacionByFolioAndEF(numFolioPrestamo, cveEntidadFinanciera);
       if(!notList.isEmpty()){
           return Response.ok(notList).build();
       }
        throw new AlternateFlowException();
    }
    
    @GET
    @Path("/consultaPorFolio/{numFolioPrestamo}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacionByFolio(@PathParam("numFolioPrestamo") String numFolioPrestamo) throws BusinessException {
       List<McltNotificacion> notList = service.getNotificacionByFolio(numFolioPrestamo);
       if(!notList.isEmpty()){
           return Response.ok(notList).build();
       }
        throw new AlternateFlowException();
    }
    
    @GET
    @Path("/consultaPorNssYEF/{nss}/{cveEntidadFinanciera}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacionByNSSAndEF(@PathParam("nss") String nss, @PathParam("cveEntidadFinanciera") Long cveEntidadFinanciera) throws BusinessException {
       List<McltNotificacion> notList = service.getNotificacionByNSSAndEF(nss, cveEntidadFinanciera);
       if(!notList.isEmpty()){
           return Response.ok(notList).build();
       }
        throw new AlternateFlowException();
    }
    
    @GET
    @Path("/consultaPorNss/{nss}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNotificacionByNSS(@PathParam("nss") String nss) throws BusinessException {
       List<McltNotificacion> notList = service.getNotificacionByNSS(nss);
       if(!notList.isEmpty()){
           return Response.ok(notList).build();
       }
        throw new AlternateFlowException();
    }

}
