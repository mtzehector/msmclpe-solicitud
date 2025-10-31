/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.text.SimpleDateFormat;
import java.util.*;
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
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudOEFRequest;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudOEFEndPointException;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEFMOSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEstadoSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEFpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByEstadosSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFechaRegistroGESpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFechaRegistroLESpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFechaVigenciaGESpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFechaVigenciaLESpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByFolioSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByNSSSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudByPromotorSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudesByCveSolicitud;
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
public class SolicitudOEFService extends BasePageableCRUDService<SolicitudOEFRequest, McltSolicitud, Long, Long> {

    @Autowired
    @Setter
    private SolicitudRepository solicitudRepository;

    @Override
    public Collection<BaseSpecification<McltSolicitud>> customConstraints(SolicitudOEFRequest model) {
        Collection<BaseSpecification<McltSolicitud>> constraints = new ArrayList<>();
        log.log(Level.INFO, ">>> SolicitudBack|SolicitudOEFService|customConstraints {0}", model);
        boolean flagNSS = false;
        boolean flagFolio = false;
        
        if (model.getNss() != null && !model.getNss().isEmpty()) {
            flagNSS = true;
            constraints.add(new SolicitudByNSSSpecification(model.getNss()));
        }
        
        if (model.getFolio() != null && !model.getFolio().isEmpty()) {
            flagFolio = true;
            constraints.add(new SolicitudByFolioSpecification(model.getFolio()));         
        }
        
        if (model.getFin() != null) {

            GregorianCalendar cal2 = new GregorianCalendar();
            SimpleDateFormat sdf2 = new SimpleDateFormat("MM/dd/YY");

            cal2.setTime(model.getFin());
            cal2.add(Calendar.DATE, 1);
            sdf2.setCalendar(cal2);
            try {
                model.setFin(new Date(sdf2.format(cal2.getTime())));
            } catch (Exception e) {
            }
            constraints.add(new SolicitudByFechaVigenciaLESpecification(model.getFin()));
        }
        
        if (model.getInicio() != null) {
            constraints.add(new SolicitudByFechaVigenciaGESpecification(model.getInicio()));
        }

        if (model.getEstadoSolicitud() != null) {
            constraints.add(new SolicitudByEstadoSpecification(model.getEstadoSolicitud()));
            if(model.getEstadoSolicitud().toValue() == 5){//Estado monto liquidar
                model.setFlagEstadoML(Boolean.TRUE);
            }
        } else {
            switch(model.getFlagRol()){
                case 1://Busqueda para Promotor 
                    constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO));
                    break;
                case 2://Busqueda para OperadorEF
                case 4://Busqueda para AdminEF
                    constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO, 
                                                                        TipoEstadoSolicitudEnum.POR_AUTORIZAR,
                                                                        TipoEstadoSolicitudEnum.AUTORIZADO,
                                                                        TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE, 
                                                                        TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR, 
                                                                        TipoEstadoSolicitudEnum.CANCELADO,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO_RECUPERACION,
                                                                        TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_ANTICIPADA,
                                                                        TipoEstadoSolicitudEnum.BAJA_COMPRA_CARTERA,
                                                                        TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_TOTAL,
                                                                        TipoEstadoSolicitudEnum.BAJA_DEFUNCION_IRRECUPERABLE,
                                                                        TipoEstadoSolicitudEnum.BAJA_IMPROCEDENCIA,
                                                                        TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION,                            
                                                                        TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR,
                                                                        TipoEstadoSolicitudEnum.PRESTAMOS_SUSPENSION_REANUDADA,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO_OTORGADO,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO_ERROR_SPES
                                                                        ));
                    break;
                case 3://Busqueda para AdminIMSS, OperadorIMSS
                    constraints.add(new SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum.INICIADO, 
                                                                        TipoEstadoSolicitudEnum.POR_AUTORIZAR,
                                                                        TipoEstadoSolicitudEnum.AUTORIZADO,
                                                                        TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE, 
                                                                        TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR, 
                                                                        TipoEstadoSolicitudEnum.CANCELADO,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO_RECUPERACION,
                                                                        TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_ANTICIPADA,
                                                                        TipoEstadoSolicitudEnum.BAJA_COMPRA_CARTERA,
                                                                        TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_TOTAL,
                                                                        TipoEstadoSolicitudEnum.BAJA_DEFUNCION_IRRECUPERABLE,
                                                                        TipoEstadoSolicitudEnum.BAJA_IMPROCEDENCIA,
                                                                        TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION,                            
                                                                        TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR,
                                                                        TipoEstadoSolicitudEnum.PRESTAMOS_SUSPENSION_REANUDADA,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO_OTORGADO,
                                                                        TipoEstadoSolicitudEnum.PRESTAMO_ERROR_SPES ));
                    break;
            }         
        }
         
        switch(model.getFlagRol()){
            case 1://Busqueda para Promotor
                constraints.add(new SolicitudByEFpecification(model.getCveEntidadFinanciera())); 
                constraints.add(new SolicitudByPromotorSpecification(model.getCvePromotor())); 
                break;
            case 2://Busqueda para operadorEF 
                if(model.getFlagEstadoML()){//cuando el estado es 5-Monto liquidar 
                    //constraints.add(new SolicitudByEFMOSpecification(model.getCveEntidadFinanciera().toString())); 
                    if(model.getSolicitudes() != null && model.getSolicitudes().size() > 0)
                    constraints.add(new SolicitudesByCveSolicitud(model.getSolicitudes()));
                }else{
                   constraints.add(new SolicitudByEFpecification(model.getCveEntidadFinanciera())); 
                }
                break;
            case 4://Busqueda ADMIN EF
                if(!model.getFlagEstadoML()){
                    constraints.add(new SolicitudByEFpecification(model.getCveEntidadFinanciera()));
                }else{
                    if(model.getSolicitudes() != null && model.getSolicitudes().size() >0){
                        constraints.add(new SolicitudesByCveSolicitud(model.getSolicitudes()));
                    }
                    
                }
                
                break;
            default:
                break;
        }
    
        return constraints;
    }

    public Page<McltSolicitud> obtenerSolicitudes(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 1 {0}", request);
        List<Sort.Order> listaOfertas;
        Page<McltSolicitud> page = null;
        log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 2 {0}", request.getPage());

        if (request.getPage() > 0) {

            listaOfertas = new ArrayList<>();
            listaOfertas.add(new Sort.Order(Direction.ASC, "numFolioSolicitud"));
            log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 3 {0}", request);
            log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 4 {0}", listaOfertas);

            page = fetch(request, listaOfertas);
            log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 5 {0}", page);

            if (page.getContent().isEmpty()) {
                return page;
            }
            return page;
        }
        throw new AlternateFlowException();
    }
    
    public Page<McltSolicitud> obtenerSolicitudesExcel(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 1 {0}", request);
         List<Sort.Order> listaOfertas;
        Page<McltSolicitud> page = null;
        int registros = 10000;
        log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 2 {0}", request.getPage());

        if (request.getPage() > 0) {
            listaOfertas = new ArrayList<>();
            listaOfertas.add(new Sort.Order(Direction.ASC, "numFolioSolicitud"));
            log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 3 {0}", request);
            log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 4 {0}", listaOfertas);

            page = fetch(request, registros,listaOfertas);
            log.log(Level.INFO, ">>> SolicitudOEFService.obtenerSolicitudes SERVICE 5 {0}", page);

            return page;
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

    public boolean existeSolicutdPorCurpONssYListaCveEstadoSolicitudId(String curp, String nss, List<Long> idsEstados) throws BusinessException {
        boolean existe = false;
        try {
            if (curp != null || curp != "")
                existe = solicitudRepository.existsByCurpAndCveEstadoSolicitudIdIn(curp, idsEstados);
            if (!existe && nss != null && nss != "")
                existe = solicitudRepository.existsByNssAndCveEstadoSolicitudIdIn(nss, idsEstados);
            return existe;
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR::SolicitudOEFService.existeSolicutdPorCurpONssYListaCveEstadoSolicitudId: Ocurrio un error desconocido al buscar en estados de solicitud {0}", e);
            throw new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_AL_EJECUTAR_CONSULTA);
        }
    }

}
