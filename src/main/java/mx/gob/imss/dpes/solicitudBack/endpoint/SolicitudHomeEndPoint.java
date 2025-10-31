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
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudHome;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudHomeService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author edgar.arenas
 */
@ApplicationScoped
@Path("/consultaSolicitudes")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudHomeEndPoint extends BaseGUIEndPoint<McltSolicitud, McltSolicitud, McltSolicitud>{
    
    @Inject
    private  SolicitudHomeService solicitudHomeService;
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSolicitudHome(SolicitudHome request)throws BusinessException {
        log.log(Level.INFO, ">>>SolicitudBack|SolicitudHomeEndPoint|getSolicitudHome: {0}", request);      
        Message<SolicitudHome> execute
                = solicitudHomeService.getSolicitudHome(request);
        return toResponse(execute);
    }
}
