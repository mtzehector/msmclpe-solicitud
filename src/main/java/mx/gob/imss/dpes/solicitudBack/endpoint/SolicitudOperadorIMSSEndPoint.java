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
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudIMSSRequest;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudOperadorIMSSService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.data.domain.Page;

/**
 *
 * @author Diego
 */
@ApplicationScoped
@Path("/solicitudOperadorIMSS")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudOperadorIMSSEndPoint extends BaseGUIEndPoint<BaseModel, McltSolicitud, BaseModel> {

    @Inject
    private SolicitudOperadorIMSSService service;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)

    public Response load(PageRequestModel<SolicitudIMSSRequest> request) throws BusinessException {

        log.log(Level.INFO, ">>>> SolicitudOperadorIMSSEndPoint ENDPOINT {0}", request);
        Page<McltSolicitud> obtenerOfertas = service.obtenerOfertas(request);
        log.log(Level.INFO, ">>>> SolicitudOperadorIMSSEndPoint ENDPOINT after obtenerOfertas: {0}", obtenerOfertas);

        if (!obtenerOfertas.getContent().isEmpty()) {
            Response ret = Response.ok(obtenerOfertas).build();
            log.log(Level.INFO, ">>>> +++ SolicitudOperadorIMSSEndPoint ret.getEntity(): {0}", ret.getEntity());

            return Response.ok(obtenerOfertas).build();
        }
        throw new AlternateFlowException();
    }
}
