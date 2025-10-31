package mx.gob.imss.dpes.solicitudBack.endpoint;


import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.interfaces.solicitud.model.Conciliacion;
import mx.gob.imss.dpes.solicitudBack.exception.ConciliacionException;
import mx.gob.imss.dpes.solicitudBack.service.ConciliacionService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.logging.Level;

@ApplicationScoped
@Path("/conciliacion/detalleConciliacion")
public class ConciliacionEndPoint extends BaseGUIEndPoint<BaseModel, BaseModel, BaseModel> {

    @Inject
    private ConciliacionService conciliacionService;

    @GET
    @Path("/casosRecuperadosPorNomina/{idEntidadFinanciera}/{periodo}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarCasosRecuperadosPorNomina(@PathParam("idEntidadFinanciera") Long cveEntidadFinanciera, @PathParam("periodo") String periodo) throws BusinessException {
        try {
            List<Conciliacion> listConciliacion = conciliacionService.buscarCasosRecuperadosPorNomina(cveEntidadFinanciera, periodo);
            if (listConciliacion == null || listConciliacion.isEmpty())
                return Response.noContent().build();

            return Response.ok(listConciliacion).build();
        }catch (BusinessException e){
            return toResponse(new Message<>(null, ServiceStatusEnum.EXCEPCION, e, null));
        }catch(Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionEndPoint.buscarCasosRecuperadosPorNomina()", e);
        }
        return toResponse(
                new Message<>(
                        null,
                        ServiceStatusEnum.EXCEPCION,
                        new ConciliacionException(ConciliacionException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                        null
                ));
    }

    @GET
    @Path("/casosNoRecuperadosPorNomina/{idEntidadFinanciera}/{periodo}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarCasosNoRecuperadosPorNomina(@PathParam("idEntidadFinanciera") Long cveEntidadFinanciera, @PathParam("periodo") String periodo) throws BusinessException {
        try {
            List<Conciliacion> listConciliacion = conciliacionService.buscarCasosNoRecuperadosPorNomina(cveEntidadFinanciera, periodo);
            if (listConciliacion == null || listConciliacion.isEmpty())
                return Response.noContent().build();

            return Response.ok(listConciliacion).build();
        }catch (BusinessException e){
            return toResponse(new Message<>(null, ServiceStatusEnum.EXCEPCION, e, null));
        }catch (Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionEndPoint.buscarCasosNoRecuperadosPorNomina()",e);
        }
        return toResponse(
                new Message<>(
                    null,
                    ServiceStatusEnum.EXCEPCION,
                        new ConciliacionException(ConciliacionException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                    null
                ));
    }

    @GET
    @Path("/buscarCasosDefuncionPorNomina/{idEntidadFinanciera}/{periodo}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarCasosDefuncionPorNomina(@PathParam("idEntidadFinanciera") Long cveEntidadFinanciera, @PathParam("periodo") String periodo) throws BusinessException{
        try {
            List<Conciliacion> listConciliacion = conciliacionService.buscarCasosDefuncionPorNomina(cveEntidadFinanciera, periodo);
            if(listConciliacion == null || listConciliacion.isEmpty())
                return Response.noContent().build();

            return Response.ok(listConciliacion).build();
        }catch (BusinessException e){
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION, e, null));
        }catch (Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionEndPoint.buscarCasosDefuncionPorNomina()", e);
        }
        return toResponse(
                new Message<>(
                null,
                        ServiceStatusEnum.EXCEPCION,
                        new ConciliacionException(ConciliacionException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                        null
        ));
    }

}
