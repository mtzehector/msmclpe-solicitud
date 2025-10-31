/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import lombok.Setter;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BasePageableCRUDService;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudIMSSRequest;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEstadosSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFolioSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByNSSSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

/**
 *
 * @author Diego
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudOperadorIMSSService extends BasePageableCRUDService<SolicitudIMSSRequest, McltSolicitud, Long, Long> {

    @Autowired
    @Setter
    private SolicitudRepository repository;

    @Override
    public Collection<BaseSpecification<McltSolicitud>> customConstraints(SolicitudIMSSRequest model) {
        Collection<BaseSpecification<McltSolicitud>> constraints = new ArrayList<>();

        if (model.getNss() != null && !model.getNss().isEmpty()) {
            constraints.add(new SolicitudByNSSSpecification(model.getNss()));
        }
        if (model.getFolio() != null && !model.getFolio().isEmpty()) {
            constraints.add(new SolicitudByFolioSpecification(model.getFolio()));
        }
        constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO,TipoEstadoSolicitudEnum.POR_AUTORIZAR
        		,TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE, TipoEstadoSolicitudEnum.AUTORIZADO));
        return constraints;
    }

    public Page<McltSolicitud> obtenerOfertas(PageRequestModel<SolicitudIMSSRequest> request) throws BusinessException {
        log.log(Level.INFO, ">>> SolicitudOperadorIMSSService obtenerOfertas SERVICE 1 {0}", request);
        List<Sort.Order> listaOfertas;
        Page<McltSolicitud> page = null;
        if (request.getPage() > 0) {
            listaOfertas = new ArrayList<>();
            listaOfertas.add(new Sort.Order(Direction.ASC, "numFolioSolicitud"));
            page = fetch(request, listaOfertas);
            log.log(Level.INFO, ">>> SolicitudOperadorIMSSService obtenerOfertas After fetch page.getContent():\n {0}",page.getContent());
            
            if (page.getContent().isEmpty()) {
                return page;
            }
            return page;
        }
        throw new AlternateFlowException();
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
