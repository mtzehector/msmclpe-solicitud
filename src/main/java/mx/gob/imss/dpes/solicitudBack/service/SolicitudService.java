/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.List;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudesbySolicitudOrigenEstadoSpecification;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author juanf.barragan
 */

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudService extends BaseCRUDService<McltSolicitud, McltSolicitud, Long, Long>{
    
    @Autowired
    private SolicitudRepository repository;
    
    public List<List<Long>> solicitudOrigen (List<List<Long>> sols){
        
        List<McltSolicitud> solicitudes = repository.findAll(new SolicitudesbySolicitudOrigenEstadoSpecification(sols));
        List<List<Long>> solis = new ArrayList();
        List<Long> ret = new ArrayList<Long>();
        int cont = 0;
        for(McltSolicitud sol : solicitudes){
            ret.add(sol.getId());
            cont++;
            if(cont == 998){
                solis.add(ret);
                ret = new ArrayList<Long>();
                cont = 0;
            }
        }
        if(ret.size() > 0){
            solis.add(ret);
        }
        
        return solis;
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
