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
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacionDocumento;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionDocumentoRepository;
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
public class CreateNotificacionDocumentoService extends BaseCRUDService<McltNotificacionDocumento,McltNotificacionDocumento, Long, Long>{

    @Autowired
    private NotificacionDocumentoRepository repository;
    
    @Override
    public JpaSpecificationExecutor<McltNotificacionDocumento> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltNotificacionDocumento, Long> getJpaRepository() {
        return repository;
    }
    
     public Message<McltNotificacionDocumento> execute(Message<McltNotificacionDocumento> request)
            throws BusinessException {        
        McltNotificacionDocumento notDocumento = save(request.getPayload());
        log.log(Level.INFO,">>>solicitudBack|CreateNotificacionDocumentoService|execute: {0}", notDocumento);
        return new Message<>(notDocumento);
    }
    
}
