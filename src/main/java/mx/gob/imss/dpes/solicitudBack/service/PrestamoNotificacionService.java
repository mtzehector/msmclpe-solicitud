/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltPrestamo_2;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo2;
import mx.gob.imss.dpes.solicitudBack.model.PrestamoRequest;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoByFolioAndEntidadSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoNotificacionRepository;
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
public class PrestamoNotificacionService extends BaseCRUDService<McltPrestamo2, McltPrestamo2, Long, Long> {
    
    @Autowired
    PrestamoNotificacionRepository repository;

    public Message<McltPrestamo2> execute(Message<PrestamoRequest> request)
            throws BusinessException {
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new PrestamoByFolioAndEntidadSpecification(request.getPayload().getFolio(),request.getPayload().getEntidadFinanciera()));
        McltPrestamo2 mcltPrestamo = findOne(constraints);
        return new Message<>(mcltPrestamo);
    }
    
    public McltPrestamo2 getPrestamoNotificacion(Long cveSolicitud) throws BusinessException {

        McltPrestamo2 prestamo = repository.findByCveSolicitud(cveSolicitud);
        log.log(Level.INFO, ">>>solicitudBack|SolicitudPersistenceService|getPrestamoNotificacion{0}", prestamo);
        return prestamo;
    }

    @Override
    public JpaSpecificationExecutor<McltPrestamo2> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltPrestamo2, Long> getJpaRepository() {
        return repository;
    }
}
