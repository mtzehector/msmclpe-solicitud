/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.model.CancelaSolicitudRequest;
import mx.gob.imss.dpes.solicitudBack.model.CancelaSolicitudResponse;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudCancelaActualizacionService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author juanf.barragan
 */

@ApplicationScoped
@Path("/solicitudcancela")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudCancelaActualizacionEndPoint extends BaseGUIEndPoint<BaseModel,BaseModel,BaseModel>{
    
    @Inject
    private SolicitudCancelaActualizacionService service;
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response CancelaSolicitud(CancelaSolicitudRequest request){
        
        CancelaSolicitudResponse response = service.CancelaSolicitud(request);
        Message<CancelaSolicitudResponse> salida = new Message<CancelaSolicitudResponse> (response);
        
        return toResponse(salida);
    }
    
}
