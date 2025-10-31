package mx.gob.imss.dpes.solicitudBack.endpoint;

import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudEndpointException;
import mx.gob.imss.dpes.solicitudBack.service.*;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.logging.Level;

@ApplicationScoped
@Path("/solicitud")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudConteoEndPoint extends BaseGUIEndPoint<McltSolicitud, McltSolicitud, McltSolicitud> {

    @Inject
    private SolicitudConsultaNativaService solicitudConsultaNativaService;

    @GET
    @Path("/conteo/{curp}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerConteoDeSolicitudesPorCURPPensionado(@PathParam("curp") String curp) {
        try {
            return Response.ok(solicitudConsultaNativaService.obtenerConteoDeSolicitudesPorCURPPensionado(curp)).
                    build();
        } catch (BusinessException e) {
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION, e, null));
        } catch (Exception e) {
            log.log(Level.SEVERE,
                    "SolicitudConteoEndPoint.obtenerConteoDeSolicitudesPorCURPPensionado - " +
                            "curp = {0}, exception = {1}", new Object[] {curp, e});
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION,
                    new SolicitudEndpointException(SolicitudEndpointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                    null));
        }
    }

}
