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
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacionPrestamo;
import mx.gob.imss.dpes.solicitudBack.repository.McltNotificacionRepository;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionPrestamoRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author edgar.arenas
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class CreateNotificacionPrestamoService extends BaseCRUDService<McltNotificacionPrestamo,McltNotificacionPrestamo, Long, Long>{
    
    @Autowired
    private NotificacionPrestamoRepository repository;

    @Override
    public JpaSpecificationExecutor<McltNotificacionPrestamo> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltNotificacionPrestamo, Long> getJpaRepository() {
        return repository;
    }
    
    public Message<McltNotificacionPrestamo> execute(Message<McltNotificacionPrestamo> request)
            throws BusinessException {        
        McltNotificacionPrestamo notPrestamo = save(request.getPayload());
        log.log(Level.INFO,">>>solicitudBack|CreateNotificacionPrestamoService|execute: {0}", notPrestamo);
        return new Message<>(notPrestamo);
    }
}
