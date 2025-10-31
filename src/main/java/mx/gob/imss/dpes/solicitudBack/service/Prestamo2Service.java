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
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo;
import mx.gob.imss.dpes.solicitudBack.model.PrestamoRequest;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoByFolioAndEntidadSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoRepository;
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
public class Prestamo2Service extends BaseCRUDService<McltPrestamo, McltPrestamo, Long, Long> {

    @Autowired
    private PrestamoRepository repository;

    public Message<McltPrestamo> execute(Message<PrestamoRequest> request)
            throws BusinessException {
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new PrestamoByFolioAndEntidadSpecification(request.getPayload().getFolio(),request.getPayload().getEntidadFinanciera()));
        McltPrestamo mcltSolicitud = findOne(constraints);
        return new Message<>(mcltSolicitud);
    }


    @Override
    public JpaSpecificationExecutor<McltPrestamo> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltPrestamo, Long> getJpaRepository() {
        return repository;
    }

}
