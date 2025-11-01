/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.util.List;
import java.util.logging.Level;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.interfaces.prestamo.model.PrestamoVigente;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudVigenteRequest;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEntidadFinanciera;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoInsumoTa;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoVigente;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudEndpointException;
import mx.gob.imss.dpes.solicitudBack.service.EntidadFinancieraService;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoInsumoTAService;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoVigenteService;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudVigentePagService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.data.domain.Page;

/**
 *
 * @author gabriel.rios
 */
@ApplicationScoped
@Path("/solicitudesvigentespag")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudesVigentesPagEndPoint extends BaseGUIEndPoint<BaseModel, McltSolicitud, BaseModel> {
    
    @Inject
    private SolicitudVigentePagService service;
    
    @Inject
    private PrestamoVigenteService prestamoService;
    
    @Inject
    private EntidadFinancieraService entidadFinancieraService;

    @Inject
    private PrestamoInsumoTAService prestamoInsumoTAService;
    

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response load(PageRequestModel<SolicitudVigenteRequest> request) throws BusinessException {
  
        log.log(Level.INFO, ">>> solicitudBack SolicitudesVigentesPagEndPoint request= {0} ", request);
        Page<McltSolicitud> obtenerOfertas = service.obtenerSolicitudes(request);
        log.log(Level.INFO, ">>> solicitudBack SolicitudesVigentesPagEndPoint response= {0} ", obtenerOfertas);
        
        if (!obtenerOfertas.getContent().isEmpty()) {
            return Response.ok(obtenerOfertas).build();
        }
        throw new AlternateFlowException();
        
        //return Response.ok(obtenerOfertas).build();
    }
    
    @POST
    @Path("/all")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response loadAll(PageRequestModel<SolicitudVigenteRequest> request) throws BusinessException {
  
        log.log(Level.INFO, ">>> solicitudBack SolicitudesVigentesPagEndPoint request= {0} ", request);
        List<McltSolicitud> obtenerOfertas = service.obtenerSolicitudesAll(request);
        log.log(Level.INFO, ">>> solicitudBack SolicitudesVigentesPagEndPoint response= {0} ", obtenerOfertas);
        
        if (obtenerOfertas.size()>0) {
            return Response.ok(obtenerOfertas).build();
        }
        throw new AlternateFlowException();
        
        //return Response.ok(obtenerOfertas).build();
    }
    
    @POST
    @Path("/prestamo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrestamo(Long cveSolicitud) {
        try {
            McltPrestamoVigente prestamo
                    = prestamoService.findByCveSolicitud(cveSolicitud);
            if (prestamo != null) {
                McltPrestamoInsumoTa mcltPrestamoInsumoTa = prestamoInsumoTAService.findByCveSolicitud(cveSolicitud);

                MclcEntidadFinanciera mclcEntidadFinanciera = null;
                if (prestamo.getCveCondicionOferta() != null) {
                    mclcEntidadFinanciera = entidadFinancieraService.findById(prestamo.getCveCondicionOferta().
                        getCveEntidadFinanciera());
                }
                PrestamoVigente prestamoVigente = new PrestamoVigente();
                prestamoVigente.setCat(
                    (mcltPrestamoInsumoTa != null && mcltPrestamoInsumoTa.getCat() != null) ?
                        mcltPrestamoInsumoTa.getCat().doubleValue() : (
                            (prestamo.getCveCondicionOferta() != null
                                && prestamo.getCveCondicionOferta().getPorCat() != null) ?
                            prestamo.getCveCondicionOferta().getPorCat().doubleValue() : null
                        )
                );

                prestamoVigente.setDescuentoMensual(
                    prestamo.getImpDescuentoNomina() != null ? prestamo.getImpDescuentoNomina().doubleValue() : null);
                prestamoVigente.setMonto(
                    prestamo.getImpMontoSol() != null ? prestamo.getImpMontoSol().doubleValue() : null);
                prestamoVigente.setNomEntidadFinanciera(
                    mclcEntidadFinanciera != null ? mclcEntidadFinanciera.getNombreComercial() : null);
                return toResponse(new Message<>(prestamoVigente));
            }
            return toResponse(new Message<>());
        } catch (BusinessException e) {
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION, e, null));
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR SolicitudesVigentesPagEndPoint.getPrestamo ", e);
            return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION,
                    new SolicitudEndpointException(SolicitudEndpointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                    null));
        }
    }
    
}
