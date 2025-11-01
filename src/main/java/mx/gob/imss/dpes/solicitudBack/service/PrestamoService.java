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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.model.PrestamoRequest;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFolioSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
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
public class PrestamoService extends BaseCRUDService<McltSolicitud, McltSolicitud, Long, Long> {

    @Autowired
    private SolicitudRepository repository;

    public Message<McltSolicitud> execute(Message<PrestamoRequest> request)
            throws BusinessException {
        log.log(Level.INFO,"Folio: {0}", request.getPayload().getFolio());
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new SolicitudByFolioSpecification(request.getPayload().getFolio()));
        McltSolicitud mcltSolicitud = findOne(constraints);
        return new Message<>(mcltSolicitud);
    }

    @Override
    public JpaSpecificationExecutor<McltSolicitud> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltSolicitud, Long> getJpaRepository() {
        return repository;
    }

}
