package mx.gob.imss.dpes.solicitudBack.service;

import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.interfaces.prestamo.model.PrestamoBuscar;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudOEFRequest;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudOEFEndPointException;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamosBuscarRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class ReporteExcelPrestamosService  {

    @Autowired
    private PrestamosBuscarRepository repository;
    private Logger log = Logger.getLogger(getClass().getName());

    public List<PrestamoBuscar> buscarPrestamos(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        try {
            boolean existenPrestamosPorLiquidar = false;
            List<Object> listaIds = null;
            if( (request.getModel().getFlagRol() == 2 || request.getModel().getFlagRol() == 4 ||
                    request.getModel().getFlagRol() == 10) &&
                    (request.getModel().getEstadoSolicitud() != null &&
                            request.getModel().getEstadoSolicitud().toValue() == 5)){
                    listaIds = repository.obtenerPrestamosMontoPorLiquidar(request);
                    if (listaIds != null && !listaIds.isEmpty())
                        existenPrestamosPorLiquidar = true;
            }
            return repository.buscarPrestamos(request, existenPrestamosPorLiquidar);
        }catch (BusinessException e){
            throw new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_AL_EJECUTAR_CONSULTA);
        } catch (Exception e){
            log.log(Level.SEVERE, "ERROR ReporteExcelPrestamosService.buscarPrestamos()");
        }
        throw new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO);

    }

}
