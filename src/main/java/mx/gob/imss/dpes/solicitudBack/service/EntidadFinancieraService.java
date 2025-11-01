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
import mx.gob.imss.dpes.interfaces.prestamo.model.PrestamoVigenteRequest;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEntidadFinanciera;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo;
import mx.gob.imss.dpes.solicitudBack.exception.PrestamoServiceException;
import mx.gob.imss.dpes.solicitudBack.model.PrestamoRequest;
import mx.gob.imss.dpes.solicitudBack.repository.MclcEntidadFinancieraRepository;
import mx.gob.imss.dpes.solicitudBack.repository.PrestamoByFolioAndEntidadSpecification;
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
public class EntidadFinancieraService extends BaseCRUDService<MclcEntidadFinanciera, MclcEntidadFinanciera, Long, Long> {

    @Autowired
    private MclcEntidadFinancieraRepository repository;

    public MclcEntidadFinanciera findById(Long id)
        throws BusinessException {
        try {
            //log.log(Level.INFO,">>> EntidadFinancieraService id()= {0}", id);
            MclcEntidadFinanciera mclcEntidadFinanciera = repository.findById(id);
            return mclcEntidadFinanciera;
        } catch(Exception e) {
            log.log(Level.SEVERE,"ERROR EntidadFinancieraService = ", e);
            throw new PrestamoServiceException(PrestamoServiceException.ERROR_DE_LECTURA_DE_BD);
        }
    }

    @Override
    public JpaSpecificationExecutor<MclcEntidadFinanciera> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<MclcEntidadFinanciera, Long> getJpaRepository() {
        return repository;
    }

}
