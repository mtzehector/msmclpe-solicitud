/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudConsultaNativaRepositoryException;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudEndpointException;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudesbyEstadoFechaSpecification;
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
public class SolicitudPersistenceService extends BaseCRUDService<McltSolicitud, McltSolicitud, Long, Long> {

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

    public Message<McltSolicitud> execute(Message<McltSolicitud> request) throws BusinessException {
        try {
            Long estadoSolicitud = request.getPayload().getCveEstadoSolicitud().getId();

            if (
                estadoSolicitud != null && (
                    estadoSolicitud == TipoEstadoSolicitudEnum.AUTORIZADO.getTipo() ||
                    estadoSolicitud == TipoEstadoSolicitudEnum.CANCELADO.getTipo()
                )
            ) {
                request.getPayload().setIndSIPREStatus(0L);
                request.getPayload().setFecSIPREModifica(null);
            }

            McltSolicitud saved = save(request.getPayload());

            return new Message<>(saved);
        } catch (Exception e) {
            log.log(Level.SEVERE, "SolicitudPersistenceService.execute: [" + request + "]", e);
        }

        throw new SolicitudEndpointException(SolicitudEndpointException.ERROR_SERVICIO_SOLICITUD_PERSISTENCE);
    }
    
    public Message<McltSolicitud> cambioEstadoPreSIPRE(Message<McltSolicitud> request) throws BusinessException {
        try {
            McltSolicitud saved = save(request.getPayload());
            return new Message<>(saved);
        } catch (Exception e) {
            log.log(Level.SEVERE, "SolicitudPersistenceService.execute: [" + request + "]", e);
        }
        throw new SolicitudEndpointException(SolicitudEndpointException.ERROR_SERVICIO_SOLICITUD_PERSISTENCE);
    }

    public McltSolicitud consultaSolicitudNotificacion(String numSolicitud, Long cveEntidadFinanciera) throws BusinessException {

        McltSolicitud solicitud = repository.findByNumFolioSolicitudAndCveEntidadFinanciera(numSolicitud, cveEntidadFinanciera);
        log.log(Level.INFO, ">>>solicitudBack|SolicitudPersistenceService|consultaSolicitudNotificacion{0}", solicitud);
        if (solicitud != null) {
            return solicitud;
        } else {
            McltSolicitud sol = new McltSolicitud();
            sol.setCurp("sinresultados");
            return sol;
        }

    }

    public List<McltSolicitud> consultarByCveNotificacion(Long cveNotificacion) throws BusinessException {

        List<McltSolicitud> solicitud = repository.consultarByCveNotificacion(cveNotificacion);
        log.log(Level.INFO, ">>>solicitudBack|SolicitudPersistenceService|consultaSolicitudNotificacion{0}", solicitud);
        return solicitud;

    }
    
    public List<McltSolicitud> consultaPendienteCep() throws BusinessException {
        try {
            //log.log(Level.INFO, ">>>Consulta de solicitudes pendientes de cep del dia");
            List<BaseSpecification> especificaciones = new ArrayList<>();
            List<McltSolicitud> lista = repository.findAll(new SolicitudesbyEstadoFechaSpecification());
            return lista;
        } catch (Exception e) {
            log.log(Level.SEVERE, "SolicitudPersistenceService.consultaPendienteCep", e);
        }

        throw new SolicitudConsultaNativaRepositoryException(
                SolicitudConsultaNativaRepositoryException.ERROR_DE_LECTURA_DE_BD);
    }
}
