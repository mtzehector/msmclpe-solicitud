/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoVigente;
import mx.gob.imss.dpes.solicitudBack.exception.PrestamoServiceException;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoVigenteRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author gabriel.rios
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class PrestamoVigenteService extends BaseCRUDService<McltPrestamoVigente, McltPrestamoVigente, Long, Long> {

    @Autowired
    private PrestamoVigenteRepository repository;

    
    
    public McltPrestamoVigente findByCveSolicitud(Long cveSolicitud)
        throws BusinessException {
        try {
            //log.log(Level.INFO,">>>PrestamoVigenteService cveSolicitud()= {0}", cveSolicitud);
            McltPrestamoVigente mcltPrestamo = repository.findByCveSolicitud(cveSolicitud);
            return mcltPrestamo;
        } catch(Exception e) {
            log.log(Level.SEVERE,"Error PrestamoVigenteService.findByCveSolicitud - ", e);
            throw new PrestamoServiceException(PrestamoServiceException.ERROR_DE_LECTURA_DE_BD);
        }
    }

    @Override
    public JpaSpecificationExecutor<McltPrestamoVigente> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltPrestamoVigente, Long> getJpaRepository() {
        return repository;
    }

}
