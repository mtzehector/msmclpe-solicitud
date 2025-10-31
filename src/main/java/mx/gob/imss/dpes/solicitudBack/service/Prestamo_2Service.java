/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.List;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo2;
import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltPrestamo_2;
import mx.gob.imss.dpes.solicitudBack.repository.Prestamo_2Repository;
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
public class Prestamo_2Service extends BaseCRUDService<McltPrestamo_2, McltPrestamo_2, Long, Long> {

    @Autowired
    private Prestamo_2Repository repository;

    public List<McltPrestamo_2> consultaPrestamo(Long cveNotificacion) {
        return repository.consultarByCveNotificacion(cveNotificacion);
    }

    @Override
    public JpaSpecificationExecutor<McltPrestamo_2> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltPrestamo_2, Long> getJpaRepository() {
        return repository;
    }

}
