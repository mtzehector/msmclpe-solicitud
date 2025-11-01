/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import lombok.Setter;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.McltControlFolio;
import mx.gob.imss.dpes.solicitudBack.repository.SesionRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author Diego Velazquez
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class ObtenerSesionService extends BaseCRUDService<McltControlFolio, McltControlFolio, Long, Long>{

  @Autowired @Setter
  private SesionRepository repository;

 
  public Message<Long> execute() throws BusinessException {
            
      return new Message<>(repository.devuelveSesionPensionado());
   }
  
    @Override
    public JpaSpecificationExecutor<McltControlFolio> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltControlFolio, Long> getJpaRepository() {
        return repository;
    }
}
