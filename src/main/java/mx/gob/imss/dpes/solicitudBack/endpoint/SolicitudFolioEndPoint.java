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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud1;
import mx.gob.imss.dpes.solicitudBack.model.BusquedaFolioPromotor;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudFolio1Service;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudFolioService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author Diego Velazquez
 */
@ApplicationScoped
@Path("/solicitudFolio")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudFolioEndPoint extends BaseGUIEndPoint<BaseModel, McltSolicitud, BaseModel> {

    @Inject
    private SolicitudFolioService solicitudFolioService;
    
      @Inject
    private SolicitudFolio1Service solicitudFolio1Service;
    
    @GET
    @Path("/{numFolioSolicitud}")
    @Produces(MediaType.APPLICATION_JSON)   
    public Response consultaNumFolio(@PathParam("numFolioSolicitud") String numFolioSolicitud) throws BusinessException, AlternateFlowException {
        log.log(Level.INFO, ">>>>>>>>>BACK consultaNumFolio EndPoint  {0}", numFolioSolicitud);
        McltSolicitud solicitud = new McltSolicitud();
        solicitud.setNumFolioSolicitud(numFolioSolicitud);

        Message<McltSolicitud> response = solicitudFolioService.consultaSolicitudNumFolio(new Message<McltSolicitud>(solicitud));

        if (response.getPayload() != null) {    
            log.log(Level.INFO, ">>>>>>>>>BACK consultaNumFolio EndPoint RESULT {0}", response.getPayload());
            return toResponse(response);
        }
        throw new AlternateFlowException();
    }
    
    @POST
    @Path("/consultaFolioPromotor")
    @Produces(MediaType.APPLICATION_JSON)   
    public Response consultaNumFolioPromotor(BusquedaFolioPromotor request) throws BusinessException, AlternateFlowException {
        log.log(Level.INFO, ">>>>>>>>>BACK consultaNumFolio EndPoint  {0}", request);
        McltSolicitud solicitud = new McltSolicitud();
        solicitud.setNumFolioSolicitud(request.getNumFolio());
        solicitud.setCveEntidadFinanciera(request.getCveEntidadFinanciera());
        solicitud.setCvePromotor(request.getCvePromotor());

        Message<McltSolicitud> response = solicitudFolioService.consultaSolicitudNumFolioPromotor(new Message<McltSolicitud>(solicitud));
        
        if (response.getPayload() != null) {   
            log.log(Level.INFO, ">>>>>>>>>BACK consultaNumFolio EndPoint RESULT {0}", response.getPayload());
            return toResponse(response);
        }
        throw new AlternateFlowException();
    }
}
