package mx.gob.imss.dpes.solicitudBack.endpoint;

import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.interfaces.entidadfinanciera.model.ConciliacionRequest;
import mx.gob.imss.dpes.solicitudBack.assembler.ReportePorCuentaContableAssembler;
import mx.gob.imss.dpes.solicitudBack.exception.ReporteEFPorCuentaContableException;
import mx.gob.imss.dpes.solicitudBack.model.ReportePorCuentaContable;
import mx.gob.imss.dpes.solicitudBack.service.ReporteEFPorCuentaContableService;
import mx.gob.imss.dpes.solicitudBack.validation.ValidaReporteEFPorCuentaContable;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.logging.Level;

@ApplicationScoped
@Path("/conciliacion")
public class ConciliacionEFPorCuentaContableEndPoint extends BaseGUIEndPoint<BaseModel, BaseModel, BaseModel> {

    @Inject
    private ReporteEFPorCuentaContableService reporteService;
    @Inject
    private ValidaReporteEFPorCuentaContable validar;
    @Inject
    private ReportePorCuentaContableAssembler reporteAssembler;

    @POST
    @Path("/reportePorCuentaContable")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerDatosReporte(ConciliacionRequest request) throws BusinessException {
        try {
           if (!validar.validaRequest(request))
               throw new ReporteEFPorCuentaContableException(ReporteEFPorCuentaContableException.MENSAJE_DE_SOLICITUD_INCORRECTO);

            List<ReportePorCuentaContable> lista = reporteService.obtenerDatosReporte(request);
            if (lista == null || lista.isEmpty())
                return Response.noContent().build();

            return Response.ok(
                    reporteAssembler.assembleList(lista)
            ).build();
        }catch (BusinessException e){
            return toResponse(new Message<>(null, ServiceStatusEnum.EXCEPCION, e, null));
        }catch(Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionEFPorCuentaContableEndPoint.obtenerDatosReporte()", e);
        }
        return toResponse(
                new Message<>(
                        null,
                        ServiceStatusEnum.EXCEPCION,
                        new ReporteEFPorCuentaContableException(ReporteEFPorCuentaContableException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                        null
                ));

    }

}
