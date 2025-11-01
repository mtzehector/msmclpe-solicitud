/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import lombok.Setter;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BasePageableCRUDService;
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.common.notificacion.model.NotificacionConsulta;
import mx.gob.imss.dpes.common.notificacion.model.NotificacionConsultaRequest;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;
import mx.gob.imss.dpes.solicitudBack.repository.McltNotificacionRepository;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByEntidadFinSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByEstadoSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByFecRegFinSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByFecRegIniSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByFecVecFinSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByFecVenIniSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByFolioSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionBySubTipoSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionByTipoSpecification;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author edgar.arenas
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class NotificacionConsultaService extends BasePageableCRUDService<NotificacionConsultaRequest, McltNotificacion, Long, Long> {
   
    @Autowired
    @Setter
    private McltNotificacionRepository repository;

    @Override
    public JpaSpecificationExecutor<McltNotificacion> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltNotificacion, Long> getJpaRepository() {
        return repository;
    }
    
    @Override
    public Collection<BaseSpecification<McltNotificacion>> customConstraints(NotificacionConsultaRequest model) {
        log.log(Level.INFO, ">>>SolicitudBack|NotificacionConsultaService|customConstraints {0}", model);
        Collection<BaseSpecification<McltNotificacion>> constraints = new ArrayList<>();
        
        if (model.getFolioNotificacion() != null && !model.getFolioNotificacion().isEmpty()) {
            constraints.add(new NotificacionByFolioSpecification(model.getFolioNotificacion()));
        }
        if (model.getCveEstadoNotificacion() != null) {
            constraints.add(new NotificacionByEstadoSpecification(model.getCveEstadoNotificacion()));
        }
        if (model.getCveEntidadFinanciera() != null) {
            constraints.add(new NotificacionByEntidadFinSpecification(model.getCveEntidadFinanciera()));
        }
        if (model.getCveTipoNotificacion() != null) {
            constraints.add(new NotificacionByTipoSpecification(model.getCveTipoNotificacion()));
        }
        if (model.getCveSubTipoNotificacion() != null) {
            constraints.add(new NotificacionBySubTipoSpecification(model.getCveSubTipoNotificacion()));
        }
        if (model.getFechaRegistroInicio() != null) {
            constraints.add(new NotificacionByFecRegIniSpecification(model.getFechaRegistroInicio()));
        }
        if (model.getFechaRegistroFin() != null) {
            constraints.add(new NotificacionByFecRegFinSpecification(fechasFin(model.getFechaRegistroFin())));
        }
        if (model.getFechaVencimientoInicio() != null) {
            constraints.add(new NotificacionByFecVenIniSpecification(model.getFechaVencimientoInicio()));
        }
        if (model.getFechaVencimientoFin() != null) {
            constraints.add(new NotificacionByFecVecFinSpecification(fechasFin(model.getFechaVencimientoFin())));
        }
        return constraints;
    }
    
    public Page<McltNotificacion> obtenerNotificaciones(PageRequestModel<NotificacionConsultaRequest> request) throws BusinessException {
         log.log(Level.INFO, ">>>SolicitudBack|NotificacionConsultaService|obtenerNotificaciones {0}", request);
         List<Sort.Order> listaNotificaciones;
         Page<McltNotificacion> page = null;
         
         if (request.getPage() > 0) {
            listaNotificaciones = new ArrayList<>();
            listaNotificaciones.add(new Sort.Order(Sort.Direction.ASC, "folioNotificacion"));
            page = fetch(request, listaNotificaciones);
            log.log(Level.INFO, ">>>SolicitudBack|NotificacionConsultaService|obtenerNotificaciones {0}", page);

            if (page.getContent().isEmpty()) {
                return page;
            }
            return page;
        }
        throw new AlternateFlowException();
    }
    
    private Date fechasFin(Date fecha){  
        log.log(Level.INFO, ">>>SolicitudBack|NotificacionConsultaService|fechasFin in {0}", fecha);
        Calendar c = Calendar.getInstance();
        c.setTime(fecha);
        c.add(Calendar.DATE, 1);
        fecha = c.getTime();
        log.log(Level.INFO, ">>>SolicitudBack|NotificacionConsultaService|fechasFin out {0}", fecha);
        return fecha;
    }
}
