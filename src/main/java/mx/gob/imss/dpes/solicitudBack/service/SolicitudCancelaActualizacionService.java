/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import lombok.Setter;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEstadoSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.model.CancelaSolicitudRequest;
import mx.gob.imss.dpes.solicitudBack.model.CancelaSolicitudResponse;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEstadosSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByGpoFamiliarSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByNSSSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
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
public class SolicitudCancelaActualizacionService extends BaseCRUDService<McltSolicitud, McltSolicitud, Long, Long>{
    
    @Autowired
    @Setter
    private SolicitudRepository repository;
    
    @Override
    public JpaSpecificationExecutor<McltSolicitud> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltSolicitud, Long> getJpaRepository() {
        return repository;
    }  
    
    public CancelaSolicitudResponse CancelaSolicitud(CancelaSolicitudRequest request){
        
        CancelaSolicitudResponse response = new CancelaSolicitudResponse();
        List<McltSolicitud> lista = new ArrayList<McltSolicitud>();
        response.setListaCancelados(lista);
        Collection<BaseSpecification> constraints = new ArrayList<>();
            constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO,
                                                                TipoEstadoSolicitudEnum.POR_AUTORIZAR,
                                                                TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR,
                                                                TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION,
                                                                TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR)); 
            constraints.add(new SolicitudByNSSSpecification(request.getNss()));
            
            MclcEstadoSolicitud est = new MclcEstadoSolicitud();
            est.setId(6L); 
            List<McltSolicitud> solicitudes = load(constraints);
            
            if(solicitudes.size() != 0){
                for(McltSolicitud sol : solicitudes){
                    sol.setCveEstadoSolicitud(est);      
                    sol.setMotivoBajaSolicitud("9"); 
                    McltSolicitud saved = save(sol);
                    response.getListaCancelados().add(saved);
                }
            }
        
        
        return response;
    }
    
    
}
