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
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.McltControlFolio;
import mx.gob.imss.dpes.solicitudBack.exception.ControlEndpointException;
import mx.gob.imss.dpes.solicitudBack.repository.ControlFolioRepository;
import mx.gob.imss.dpes.solicitudBack.repository.NumControlByAnioAndDelegacionSpecification;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author eduardo.loyo
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class ControlFolioPersistenceService extends BaseCRUDService<McltControlFolio, McltControlFolio, Long, Long> {

    @Autowired
    private ControlFolioRepository repository;

    @Override
    public JpaSpecificationExecutor<McltControlFolio> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltControlFolio, Long> getJpaRepository() {
        return repository;
    }

    
    public Message<McltControlFolio> execute(Message<McltControlFolio> request) throws BusinessException {
        try {
            // 1. La bucamos por año y delegación
            // 1.a Preparar la especificacion
            Collection<BaseSpecification> constraints = new ArrayList<>();
            constraints.add(new NumControlByAnioAndDelegacionSpecification(request.getPayload().getNumAnio(),
                    request.getPayload().getDelegacion()));
            McltControlFolio entity = findOne(constraints);
            // Si existe el número de control lo devolvemos con el número consecutivo +1,
            //      de lo contrario la creamos y la devolvemos

            if (entity != null) {
                entity.setNumConsecutivo(entity.getNumConsecutivo() + 1);
                McltControlFolio saved = save(entity);
                return new Message<>(saved);
            }

            request.getPayload().setNumConsecutivo(1);
            McltControlFolio saved = save(request.getPayload());
            return new Message<>(saved);
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR ControlFolioPersistenceService.execute - [" + request + "]", e);
            throw new ControlEndpointException(ControlEndpointException.ERROR_DE_LECTURA_DE_BD);
        }
    }

}
