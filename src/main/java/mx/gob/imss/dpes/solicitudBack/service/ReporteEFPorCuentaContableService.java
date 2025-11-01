package mx.gob.imss.dpes.solicitudBack.service;

import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.interfaces.entidadfinanciera.model.ConciliacionRequest;
import mx.gob.imss.dpes.solicitudBack.exception.ReporteEFPorCuentaContableException;
import mx.gob.imss.dpes.solicitudBack.model.ReportePorCuentaContable;
import mx.gob.imss.dpes.solicitudBack.repository.ReporteEFPorCuentaContableRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class ReporteEFPorCuentaContableService {

    @Autowired
    private ReporteEFPorCuentaContableRepository repository;
    private Logger log = Logger.getLogger(this.getClass().getName());

    public List<ReportePorCuentaContable> obtenerDatosReporte(ConciliacionRequest request) throws BusinessException{
        try {
            return repository.ejecutarConsulta(
                    Arrays.asList(request.getArregloIdEntidadFinanciera()),
                    request.getPeriodo()
            );
        }catch (Exception e){
            log.log(Level.SEVERE, "ERROR ReporteEFPorCuentaContableService.obtenerDatosReporte()",e);
            throw new ReporteEFPorCuentaContableException(ReporteEFPorCuentaContableException.ERROR_AL_EJECUTAR_CONSULTA);
        }
    }

}
