/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.interceptor.Interceptors;
import javax.persistence.criteria.Predicate;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.persistence.RegistroActivoSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.service.ServiceDefinition;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudRequestModel;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudesVigentesBySolicitanteSpecification;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
/**
 *
 * @author antonio
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudesVigentesPersistenceService extends BaseCRUDService<McltSolicitud, McltSolicitud, Long, Long>{

  @Autowired
  private SolicitudRepository repository;
  
  @Override
  public JpaSpecificationExecutor<McltSolicitud> getRepository() {
      return repository;
  }

  @Override
  public JpaRepository<McltSolicitud, Long> getJpaRepository() {
      return repository;
  }
  
  public List<McltSolicitud> findBySolicitante( SolicitudRequestModel request)  throws
          BusinessException {
      
        //Filtramos por nss y grupo familiar
    Collection<BaseSpecification> constraints = new ArrayList<>();
    constraints.add( new SolicitudesVigentesBySolicitanteSpecification( request ) );
    
    return  load(constraints);
            
  }

  
  
}
