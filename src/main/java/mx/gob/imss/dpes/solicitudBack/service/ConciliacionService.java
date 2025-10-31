package mx.gob.imss.dpes.solicitudBack.service;

import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.interfaces.solicitud.model.Conciliacion;
import mx.gob.imss.dpes.solicitudBack.exception.ConciliacionException;
import mx.gob.imss.dpes.solicitudBack.repository.ConciliacionRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class ConciliacionService {

    @Autowired
    private ConciliacionRepository repository;
    private Logger log = Logger.getLogger(this.getClass().getName());

    public List<Conciliacion> buscarCasosRecuperadosPorNomina(Long cveEntidadFinanciera, String periodo) throws BusinessException {
        try {
            String query = repository.buscarCasosRecuperadosPorNomina();
            return repository.ejecutarConsulta(query, cveEntidadFinanciera, periodo);
        }catch (Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionService.buscarCasosRecuperadosPorNomina()",e);
            throw new ConciliacionException(ConciliacionException.ERROR_DE_LECTURA_DE_BD);
        }
    }

    public List<Conciliacion> buscarCasosNoRecuperadosPorNomina(Long cveEntidadFinanciera, String periodo) throws BusinessException{
        try {
            String query = repository.buscarCasosNoRecuperadosPorNomina();
            return repository.ejecutarConsulta(query, cveEntidadFinanciera, periodo);
        }catch (Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionService.buscarCasosNoRecuperadosPorNomina()",e);
            throw new ConciliacionException(ConciliacionException.ERROR_DE_LECTURA_DE_BD);
        }
    }

    public List<Conciliacion> buscarCasosDefuncionPorNomina(Long cveEntidadFinanciera, String periodo) throws BusinessException{
        try {
            String query = repository.buscarCasosDefuncionPorNomina();
            return repository.ejecutarConsulta(query, cveEntidadFinanciera, periodo);
        }catch (Exception e){
            log.log(Level.SEVERE, "ERROR ConciliacionService.buscarCasosDefuncionPorNomina()",e);
            throw new ConciliacionException(ConciliacionException.ERROR_DE_LECTURA_DE_BD);
        }
    }

}
