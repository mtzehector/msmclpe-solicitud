/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltNotificacion_2;
import mx.gob.imss.dpes.solicitudBack.repository.McltNotificacion_2Repository;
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
public class CreateNotificacion_2Service extends BaseCRUDService<McltNotificacion_2, McltNotificacion_2, Long, Long> {

    @Autowired
    private McltNotificacion_2Repository repository;

    @Override
    public JpaSpecificationExecutor<McltNotificacion_2> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltNotificacion_2, Long> getJpaRepository() {
        return repository;
    }

    public Message<McltNotificacion_2> getFolioNotificacionByCve(Long cveNotificacion) throws BusinessException {
        McltNotificacion_2 not = repository.findOne(cveNotificacion);
        return new Message<>(not);
    }
    

}
