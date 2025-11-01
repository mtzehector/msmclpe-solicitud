/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;
import mx.gob.imss.dpes.solicitudBack.repository.McltNotificacionRepository;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionRepository;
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
public class CreateNotificacionService extends BaseCRUDService<McltNotificacion, McltNotificacion, Long, Long> {

    @Autowired
    private McltNotificacionRepository repository;

    @Autowired
    private NotificacionRepository rep;

    public Message<McltNotificacion> execute(Message<McltNotificacion> request)
            throws BusinessException {
        log.log(Level.INFO, ">>>solicitudBack|CreateNotificacionService|execute: {0}", request.getPayload());
        McltNotificacion notificacion = save(request.getPayload());
        return new Message<>(notificacion);
    }

    public Message<McltNotificacion> getFolioNotificacion() throws BusinessException {
        String ultimoFolio = rep.getFolioNotificacion();
        McltNotificacion not = new McltNotificacion();
        not.setFolioNotificacion(ultimoFolio);
        return new Message<>(not);
    }
    
    public List<McltNotificacion> getNotificacionByFolioAndEF(String numFolioPrestamo, Long cveEntidadFin) throws BusinessException {
        List<McltNotificacion> notificaciones = repository.getNotificacionByFolioAndEF(numFolioPrestamo, cveEntidadFin);
        log.log(Level.INFO, ">>>solicitudBack|CreateNotificacionService|getNotificacionByNSSAndEF{0}", notificaciones.size());
        return notificaciones;
    }
    
    public List<McltNotificacion> getNotificacionByFolio(String numFolioPrestamo) throws BusinessException {
        List<McltNotificacion> notificaciones = repository.getNotificacionByFolio(numFolioPrestamo);
        log.log(Level.INFO, ">>>solicitudBack|CreateNotificacionService|getNotificacionByFolio{0}", notificaciones.size());
        return notificaciones;
    }
     
      public List<McltNotificacion> getNotificacionByNSSAndEF(String nss, Long cveEntidadFin) throws BusinessException {
        List<McltNotificacion> notificaciones = repository.getNotificacionByNSSAndEF(nss, cveEntidadFin);
        log.log(Level.INFO, ">>>solicitudBack|CreateNotificacionService|getNotificacionByNSSAndEF{0}", notificaciones.size());
        return notificaciones;
    }
      
       public List<McltNotificacion> getNotificacionByNSS(String nss) throws BusinessException {
        List<McltNotificacion> notificaciones = repository.getNotificacionByNSS(nss);
        log.log(Level.INFO, ">>>solicitudBack|CreateNotificacionService|getNotificacionByNSS{0}", notificaciones.size());
        return notificaciones;
    }

    @Override
    public JpaSpecificationExecutor<McltNotificacion> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<McltNotificacion, Long> getJpaRepository() {
        return repository;
    }

    public Message<McltNotificacion> getFolioNotificacionByCve(Long cveNotificacion) throws BusinessException {
        McltNotificacion not = repository.findOne(cveNotificacion);
        return new Message<>(not);
    }

}
