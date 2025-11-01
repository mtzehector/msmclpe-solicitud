/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import mx.gob.imss.dpes.common.constants.Constantes;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.AlternateFlowException;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.interfaces.prestamo.model.PrestamoBuscar;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudOEFRequest;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEntidadFinanciera;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudOEFEndPointException;
import mx.gob.imss.dpes.solicitudBack.repository.PaginationUtil;
import mx.gob.imss.dpes.solicitudBack.service.EntidadFinancieraService;
import mx.gob.imss.dpes.solicitudBack.service.PrestamoRecuperacionService;
import mx.gob.imss.dpes.solicitudBack.service.ReporteExcelPrestamosService;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudOEFService;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

/**
 * @author Diego
 */
@ApplicationScoped
@Path("/solicitudOperadorEF")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudOEFEndPoint extends BaseGUIEndPoint<BaseModel, McltSolicitud, BaseModel> {

    @Inject
    private SolicitudOEFService service;

    @Inject
    private EntidadFinancieraService efService;

    @Inject
    private PrestamoRecuperacionService prService;

    @Inject
    private SolicitudService slService;

    @Inject
    private ReporteExcelPrestamosService reporteService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response load(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        log.log(Level.INFO, ">>> solicitudBack|SolicitudOEFEndPoint {0} ", request);
        if (request.getModel().getFlagRol() == 2 || request.getModel().getFlagRol() == 4) {
            if (request.getModel().getEstadoSolicitud() != null && request.getModel().getEstadoSolicitud().toValue() == 5) {
                MclcEntidadFinanciera ef = efService.findById(request.getModel().getCveEntidadFinanciera());
                request.getModel().setFlagMontoL(true);
                List<List<Long>> sols = prService.pendienteMonto(ef.getIdSipre());
                if (sols != null && sols.size() > 0) {
                    request.getModel().setSolicitudes(slService.solicitudOrigen(sols));
                } else {
                    List<List<Long>> empty = new ArrayList();
                    List<Long> emptys = new ArrayList<Long>();
                    emptys.add(0L);
                    empty.add(emptys);
                    request.getModel().setSolicitudes(empty);
                }
            }
        }
        Page<McltSolicitud> obtenerOfertas;
        if (request.getModel().getFlagExcel()) {
            obtenerOfertas = service.obtenerSolicitudesExcel(request);
        } else {
            obtenerOfertas = service.obtenerSolicitudes(request);
        }

        if (!obtenerOfertas.getContent().isEmpty()) {
            switch (request.getModel().getFlagRol()) {
                case 2://OperadorEF
                    if (obtenerOfertas.getContent().get(0).getCveEstadoSolicitud().getId() == 5) {//Si el estado es monto liquidar
                        /*if(obtenerOfertas.getContent().get(0).getCveEntidadFinMejorOferta().equals(request.getModel().getCveEntidadFinanciera().toString())){//se valida la idEFMejorOferta vs idEF del operador*/
                        return Response.ok(obtenerOfertas).build();
                        /*}else{
                          throw new AlternateFlowException();
                        }*/
                    } else {
                        //if(obtenerOfertas.getContent().get(0).getCveEntidadFinanciera().intValue() == request.getModel().getCveEntidadFinanciera()){//se valida la idEF de la solicitud vs idEF del operador
                        return Response.ok(obtenerOfertas).build();
                        //}else{
                        //throw new AlternateFlowException();
                        //}
                    }
                case 1://Promotor
                case 4://Admin EF
                case 3://Admin y Operador IMSS
                    return Response.ok(obtenerOfertas).build();
            }
        }
        throw new AlternateFlowException();

    }

    @POST
    @Path("/buscarPrestamos")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarPrestamos(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        try {
            List<PrestamoBuscar> listPrestamos = reporteService.buscarPrestamos(request);
            if (listPrestamos == null || listPrestamos.isEmpty())
                return Response.noContent().build();

            Pageable pageable = new PageRequest((request.getPage() - 1), Constantes.DIEZ);
            Page<PrestamoBuscar> page = PaginationUtil.paginateList(pageable, listPrestamos);
            return Response.ok(page).build();
        }catch (BusinessException e){
            return toResponse(new Message<>(null, ServiceStatusEnum.EXCEPCION, e, null));
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR SolicitudOEFEndPoint.buscarPrestamos() ", e);
            return toResponse(new Message(
                    null,
                    ServiceStatusEnum.EXCEPCION,
                    new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                    null
            ));
        }
    }

    @POST
    @Path("/reporteExcelPrestamos")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerInformacionReporteExcel(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        try {
            List<PrestamoBuscar> listPrestamos = reporteService.buscarPrestamos(request);
            if (listPrestamos == null || listPrestamos.isEmpty())
                return Response.noContent().build();

            return Response.ok(listPrestamos).build();
        }catch (BusinessException e){
            return toResponse(new Message<>(null, ServiceStatusEnum.EXCEPCION, e, null));
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR SolicitudOEFEndPoint.obtenerInformacionReporteExcel() ", e);
            return toResponse(new Message(
                    null,
                    ServiceStatusEnum.EXCEPCION,
                    new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                    null
            ));
        }
    }

    /**
     * Regresa boolean en caso de que el pensionado con curp o nss ingresado
     * tenga solicitudes en alguno de los estados de la lista de estados que se envian.
     *
     * @param  curp curp del pensionado para búsqueda
     * @param  nss numero de seguridad social del pensionado para búsqueda
     * @param  idsEstados lista de estados para la búsqueda
     * @return  existen, de tipo boolean, el indica si existe o no solicitudes en esos estados
     */
    @GET
    @Path("/existeEnEstados")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response existeSolicutdPorCurpONssYListaCveEstadoSolicitudId(@QueryParam("curp") String curp, @QueryParam("nss") String nss, @QueryParam("idsEstados") List<Long> idsEstados) {
        try {
            boolean existen = service.existeSolicutdPorCurpONssYListaCveEstadoSolicitudId(curp, nss, idsEstados);
            return Response.ok(existen).build();
        } catch (BusinessException e) {
            return toResponse(new Message(
                    null,
                    ServiceStatusEnum.EXCEPCION,
                    e,
                    null
            ));
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR::SolicitudOEFEndPoint.existeSolicutdPorCurpONssYListaCveEstadoSolicitudId: Ocurrio un error desconocido al buscar en estados de solicitud {0}", e);
            return toResponse(new Message(
                    null,
                    ServiceStatusEnum.EXCEPCION,
                    new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),
                    null
            ));
        }
    }


}
