/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import lombok.Setter;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BasePageableCRUDService;
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudVigenteRequest;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEstadoSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEFpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEstadosSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFechaVigenciaGESpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFechaVigenciaLESpecification;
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
 * @author gabriel.rios
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudVigentePagService extends BasePageableCRUDService<SolicitudVigenteRequest, McltSolicitud, Long, Long> {

    @Autowired
    @Setter
    private SolicitudRepository solicitudRepository;

    @Override
    public Collection<BaseSpecification<McltSolicitud>> customConstraints(SolicitudVigenteRequest model) {
        Collection<BaseSpecification<McltSolicitud>> constraints = new ArrayList<>();

        if (model.getNss() != null && !model.getNss().isEmpty()) {
            constraints.add(new SolicitudByNSSSpecification(model.getNss()));
        }
        if (model.getFolio() != null && !model.getFolio().isEmpty()) {
            constraints.add(new SolicitudByFolioSpecification(model.getFolio()));
        }

        if (model.getEstadoSolicitud() != null) {
            constraints.add(new SolicitudByEstadoSpecification(model.getEstadoSolicitud()));
        } else {
            log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudes SolicitudByEstadosSpecification");
            constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO,TipoEstadoSolicitudEnum.POR_AUTORIZAR, TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE, TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR,TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR,TipoEstadoSolicitudEnum.AUTORIZADO));
        }
        return constraints;
    }

    public Page<McltSolicitud> obtenerSolicitudes(PageRequestModel<SolicitudVigenteRequest> request) throws BusinessException {
        log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudes request.getPage()={0}", request.getPage());
        log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudes request.getPageSize()={0}", request.getPageSize());
        List<Sort.Order> listaOfertas;
        Page<McltSolicitud> page = null;
        if (request.getPage() > 0) {
            listaOfertas = new ArrayList<>();
            listaOfertas.add(new Sort.Order(Direction.ASC, "numFolioSolicitud"));
            page = fetch(request,request.getPageSize(),listaOfertas);
            log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudes After Fetch page={0}", page);
            if (page.getContent().isEmpty()) {
                return page;
            }
            return page;
        }
        throw new AlternateFlowException();
    }
    
    public List<McltSolicitud> obtenerSolicitudesAll(PageRequestModel<SolicitudVigenteRequest> request) throws BusinessException {
        log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudesAll request.getPage()={0}", request.getPage());
        log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudesAll request.getPageSize()={0}", request.getPageSize());
        List<McltSolicitud> list = null;
        if (request.getPage() > 0) {
            list = this.fetchAll(request);
            log.log(Level.INFO, ">>> SolicitudVigentePagService.obtenerSolicitudesAll After Fetch list={0}", list);
            
            return list;
        }
        throw new AlternateFlowException();
    }

    @Override
    public JpaSpecificationExecutor<McltSolicitud> getRepository() {
        return solicitudRepository;
    }

    @Override
    public JpaRepository<McltSolicitud, Long> getJpaRepository() {
        return solicitudRepository;
    }
}
