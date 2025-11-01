/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.Path;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudActivaRequest;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudActiva;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudActivaResponse;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudActivaService;
/**
 *
 * @author juanf.barragan
 */
@ApplicationScoped
@Path("/solicitudactiva")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudActivaEndPoint extends BaseGUIEndPoint<BaseModel,BaseModel,BaseModel>{
    
    @Inject
    private SolicitudActivaService service;
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response SolicitudesActivas(SolicitudActivaRequest request){
        boolean errorDatos = false;
        Message<SolicitudActivaResponse> respuesta ;
        try{
            if(request.getNss().length() != 11){
            errorDatos = true;
            }
            if(request.getGrupoFamiliar().length() != 2){
                errorDatos = true;
            }
            try{
                int gp = Integer.parseInt(request.getGrupoFamiliar());
            }catch(Exception e){
                errorDatos = true;
            }
            if(errorDatos){
                SolicitudActivaResponse respErrorDatos = new SolicitudActivaResponse();
                respErrorDatos.setCodigoError(400);
                respErrorDatos.setMensajeError("Parámetro Inválido.");
                Message<SolicitudActivaResponse> resp = new Message<SolicitudActivaResponse>(respErrorDatos);
                return toResponse(resp);
                //return Response.status(Status.BAD_REQUEST).build();
            }
            respuesta = service.verificaSolicitudesActivas(request);
        }catch(Exception e){
            SolicitudActivaResponse respErrorDatos = new SolicitudActivaResponse();
            respErrorDatos.setCodigoError(500);
            respErrorDatos.setMensajeError("Hubo un error al realizar la consulta:  "+e.getMessage());
            Message<SolicitudActivaResponse> resp = new Message<SolicitudActivaResponse>(respErrorDatos);
            return toResponse(resp);
            //return Response.status(Status.INTERNAL_SERVER_ERROR).build();
        }
        
                
        return toResponse(respuesta);
    }
    
}
