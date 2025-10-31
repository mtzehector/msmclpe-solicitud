/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.config;

import java.util.Set;
import javax.ws.rs.core.Application;

/**
 *
 * @author antonio
 */
@javax.ws.rs.ApplicationPath("webresources")
public class ApplicationConfig extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new java.util.HashSet<>();
        addRestResourceClasses(resources);
        return resources;
    }

    /**
     * Do not modify addRestResourceClasses() method. It is automatically
     * populated with all resources defined in the project. If required, comment
     * out calling this method in getClasses().
     */
    private void addRestResourceClasses(Set<Class<?>> resources) {
        resources.add(mx.gob.imss.dpes.common.exception.AlternateFlowMapper.class);
        resources.add(mx.gob.imss.dpes.common.exception.BusinessMapper.class);
        resources.add(mx.gob.imss.dpes.common.rule.MontoTotalRule.class);
        resources.add(mx.gob.imss.dpes.common.rule.PagoMensualRule.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.CalendarioNominaEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.ControFolioEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.DiaInhabilEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.NotificacionEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.PeriodoNominaEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SesionEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudActivaEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudCancelaActualizacionEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudCapacidadEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudFolioEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudHomeEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudOEFEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudOperadorIMSSEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudesVigentesEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudesVigentesPagEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.SolicitudConteoEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.ConciliacionEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.endpoint.ConciliacionEFPorCuentaContableEndPoint.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.CalculaVigenciaService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.ControlFolioPersistenceService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.CorteNominaService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.CreateNotificacionDocumentoService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.CreateNotificacionPrestamoService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.CreateNotificacionService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.CreateNotificacion_2Service.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.DiaInhabilPersistenceService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.EntidadFinancieraService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.NotificacionConsultaService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.NotificacionHomeService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.ObtenerSesionService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.Prestamo2Service.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.PrestamoNotificacionService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.PrestamoRecuperacionService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.PrestamoService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.PrestamoVigenteService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.Prestamo_2Service.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudActivaService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudCancelaActualizacionService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudFolio1Service.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudFolioService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudHomeService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudOEFService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudOperadorIMSSService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudPersistenceBajaPromotorService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudPersistenceService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudVigentePagService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudesVigentesPersistenceService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.ReporteExcelPrestamosService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.SolicitudConsultaNativaService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.ConciliacionService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.service.ReporteEFPorCuentaContableService.class);
        resources.add(mx.gob.imss.dpes.solicitudBack.assembler.ReportePorCuentaContableAssembler.class);
    }

}
