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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud1;
import mx.gob.imss.dpes.solicitudBack.repository.Solicitud1Repository;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFolio1Specification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFolioSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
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
public class SolicitudFolio1Service extends BaseCRUDService<McltSolicitud1, McltSolicitud1, Long, Long> {

    @Autowired
    private Solicitud1Repository repository;

    public Message<McltSolicitud1> consultaSolicitudNumFolio(Message<McltSolicitud1> request) throws BusinessException {
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new SolicitudByFolio1Specification(request.getPayload().getNumFolioSolicitud()));
        McltSolicitud1 mcltSolicitud = findOne(constraints);
        log.log(Level.INFO, "Objeto encontrado: {0}", mcltSolicitud);
        
        return new Message<>(mcltSolicitud);
    }

    @Override
    public JpaSpecificationExecutor<McltSolicitud1> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltSolicitud1, Long> getJpaRepository() {
        return repository;
    }

}
