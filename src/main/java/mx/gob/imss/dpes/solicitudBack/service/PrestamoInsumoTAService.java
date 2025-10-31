package mx.gob.imss.dpes.solicitudBack.service;

import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoInsumoTa;
import mx.gob.imss.dpes.solicitudBack.exception.PrestamoServiceException;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoInsumoTaRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import java.util.logging.Level;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class PrestamoInsumoTAService extends BaseCRUDService<McltPrestamoInsumoTa, McltPrestamoInsumoTa, Long, Long> {

    @Autowired
    private PrestamoInsumoTaRepository repository;

    public McltPrestamoInsumoTa findByCveSolicitud(Long cveSolicitud)
        throws BusinessException {
        try {
            McltPrestamoInsumoTa mcltPrestamo = repository.findByCveSolicitud(cveSolicitud);
            return mcltPrestamo;
        } catch(Exception e) {
            log.log(Level.SEVERE,"Error PrestamoInsumoTAService.findByCveSolicitud - ", e);
            throw new PrestamoServiceException(PrestamoServiceException.ERROR_DE_LECTURA_DE_BD);
        }
    }

    @Override
    public JpaSpecificationExecutor<McltPrestamoInsumoTa> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltPrestamoInsumoTa, Long> getJpaRepository() {
        return repository;
    }

}
