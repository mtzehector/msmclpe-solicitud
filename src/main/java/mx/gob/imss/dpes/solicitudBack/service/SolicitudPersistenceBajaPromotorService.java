/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.interfaces.solicitud.model.Solicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author eduardo.loyo
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudPersistenceBajaPromotorService {

    @Autowired
    private SolicitudRepository repository;

    public Solicitud execute( Solicitud request) throws BusinessException {

        solicitudCambioAAsignar(request.getCvePromotor(), 1L, request.getCveEntidadFinanciera());
        
        return request;
    }
    
    private void solicitudCambioAAsignar(long cve_promotor,
            long cve_estado_solicitud,
            long cve_entidad_financiera) {

        repository.updateSolicitudAsignarPromotorPorPromotorYEstadoEspecifico(
                cve_promotor,
                cve_estado_solicitud,
                cve_entidad_financiera);

    }

}
