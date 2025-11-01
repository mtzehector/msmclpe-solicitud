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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudActiva;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudActivaRequest;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudActivaResponse;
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
public class SolicitudActivaService extends BaseCRUDService<McltSolicitud, McltSolicitud, Long, Long> { 
    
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
    
    public Message<SolicitudActivaResponse> verificaSolicitudesActivas(SolicitudActivaRequest request){
        try{
            SolicitudActivaResponse response = new SolicitudActivaResponse();
            SolicitudActiva solicitudActiva = new SolicitudActiva();
            Collection<BaseSpecification> constraints = new ArrayList<>();
            constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO,
                                                                TipoEstadoSolicitudEnum.POR_AUTORIZAR,
                                                                TipoEstadoSolicitudEnum.AUTORIZADO,
                                                                TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE,
                                                                TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR,
                                                                TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION,
                                                                TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR)); 
            constraints.add(new SolicitudByNSSSpecification(request.getNss()));
            constraints.add(new SolicitudByGpoFamiliarSpecification(request.getGrupoFamiliar()));

            List<McltSolicitud> solicitudes = load(constraints);

            if(solicitudes == null || solicitudes.isEmpty() ){
                solicitudActiva.setEstatus("0");
            }else{
                 solicitudActiva.setEstatus("1");
            }
            response.setSolicitudes(solicitudActiva);
            response.setCodigoError(200);
            response.setMensajeError("Consulta Exitosa");

            return new Message<SolicitudActivaResponse>(response);
        }catch(Exception e){
            SolicitudActivaResponse respErrorDatos = new SolicitudActivaResponse();
            respErrorDatos.setCodigoError(500);
            respErrorDatos.setMensajeError("Hubo un error al realizar la consulta:  "+e.getMessage());
            return new Message<SolicitudActivaResponse>(respErrorDatos);
        }
    }
    
    
}
