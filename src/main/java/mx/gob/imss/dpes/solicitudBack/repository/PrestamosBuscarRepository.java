package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.common.constants.Constantes;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.interfaces.prestamo.model.PrestamoBuscar;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudOEFRequest;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudOEFEndPointException;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class PrestamosBuscarRepository {

    @PersistenceContext
    private EntityManager em;
    protected final transient Logger log = Logger.getLogger(getClass().getName());

    public List<Object> obtenerPrestamosMontoPorLiquidar(PageRequestModel<SolicitudOEFRequest> request) throws BusinessException {
        try {
            return em.createNativeQuery(this.buscarPrestamosMontoPorLiquidar(request)).getResultList();
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR PrestamosBuscarRepository.obtenerPrestamosMontoPorLiquidar()", e);
            throw new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_AL_EJECUTAR_CONSULTA);
        }
    }

    public String buscarPrestamosMontoPorLiquidar(PageRequestModel<SolicitudOEFRequest> request) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT mclt_solicitud.cve_solicitud FROM mgpmclpe04.mclt_solicitud mclt_solicitud INNER JOIN mgpmclpe04.mclt_prestamo_recuperacion recuperacion ");
        sb.append("ON mclt_solicitud.cve_solicitud = recuperacion.cve_solicitud INNER JOIN mgpmclpe04.mclc_entidad_financiera entidad ");
        sb.append("ON recuperacion.num_entidad_financiera = entidad.cve_entidad_financiera_sipre ");
        sb.append("WHERE (mclt_solicitud.cve_origen_solicitud = 1 OR mclt_solicitud.cve_origen_solicitud = 4) AND mclt_solicitud.cve_estado_solicitud = 5 AND ");
        sb.append("recuperacion.monto_actualizado = 0 AND recuperacion.fec_registro_alta > to_date('18/05/2021 00:00:00','dd/mm/yyyy hh24:mi:ss') AND entidad.cve_entidad_financiera = ");
        sb.append(request.getModel().getCveEntidadFinanciera());
        return sb.toString();
    }

    public List<PrestamoBuscar> buscarPrestamos(PageRequestModel<SolicitudOEFRequest> request,
                                                boolean existenPrestamosPorLiquidar) throws BusinessException {

        Query query = em.createNativeQuery(this.obtenerConsulta(request, existenPrestamosPorLiquidar));
        try {
            return query.unwrap(org.hibernate.Query.class)
                    .setResultTransformer(Transformers.aliasToBean(PrestamoBuscar.class))
                    .getResultList();
        } catch (Exception e) {
            throw new SolicitudOEFEndPointException(SolicitudOEFEndPointException.ERROR_AL_EJECUTAR_CONSULTA);
        }
    }

    private String obtenerConsulta(PageRequestModel<SolicitudOEFRequest> request, boolean existenPrestamosPorLiquidar) {

        SimpleDateFormat format = new SimpleDateFormat(Constantes.FECHA_HORA_DD_MM_YY_HH_MM_SS);

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT solicitud.cve_solicitud as ID,solicitud.num_folio_solicitud as numerofolio,solicitud.cve_curp as curp,solicitud.num_nss as nss,");
        sb.append("pensionado.nombre as nombre,pensionado.primer_apellido as primerapellido,pensionado.segundo_apellido as segundoapellido,solicitud.cve_delegacion as cvedelegacion,");
        sb.append("delegacion.des_delegacion as delegacion,solicitud.cve_grupo_familiar as grupofamiliar,solicitud.fec_registro_alta as fechainiciofolio,");
        sb.append("solicitud.cve_origen_solicitud as cveorigensolicitud,prestamo.cve_tipo_credito as cvetipocredito,tipoCredito.des_tipo_credito as tipocredito,solicitud.cve_entidad_financiera as cveentidadfinanciera,");
        sb.append("entidadFinanciera.nom_comercial as entidadfinanciera,insumoTA.cat as cat,solicitud.cve_promotor as cvepromotor,");
        sb.append("promotor.nombre || ' ' || promotor.primer_apellido || ' ' || promotor.segundo_apellido as promotor,");
        sb.append("prestamo.imp_monto_sol as montosolicitado,prestamo.imp_descuento_nomina as descuentonomina,insumoTA.plazo as plazo,");
        sb.append("insumoTA.total_a_pagar as totalpagar,solicitud.fec_vigencia_folio as vigenciafolio,solicitud.cve_estado_solicitud as cveestado,");
        sb.append("estadoSolicitud.des_estado_solicitud as estado,");
        sb.append("solicitud.cve_subdelegacion as subdelegacion,solicitud.ref_trabajador as reftrabajador,solicitud.cve_entidad_federativa as cveentidadfederativa,");
        sb.append("solicitud.ind_sipre_status as indsiprestatus,solicitud.fec_sipre_modifica as fecsipremodifica,solicitud.cve_entidad_fin_mejor_oferta as cveentidadfinmejoroferta,");
        sb.append("pensionado.correo_electronico as pensionadocorreo,prestamo.cve_prestamo as idprestamo,prestamo.fec_primer_descuento as fecprimerdescuento,prestamo.fec_registro_alta as fecaltaprestamo,");
        sb.append("prestamo.cve_condicion_oferta as cvecondicionoferta,prestamo.cve_tipo_simulacion as cvetiposimulacion,prestamo.ref_cuenta_clabe as refcuentaclabe ");
        sb.append("FROM mgpmclpe04.mclt_solicitud solicitud LEFT JOIN mgpmclpe04.mclt_persona pensionado ON solicitud.cve_curp = pensionado.cve_curp ");
        sb.append("INNER JOIN mgpmclpe04.mclt_prestamo prestamo ON solicitud.cve_solicitud = prestamo.cve_solicitud INNER JOIN mgpmclpe04.mclt_prestamo_insumo_ta insumoTA ");
        sb.append("ON solicitud.cve_solicitud = insumoTA.cve_solicitud LEFT JOIN mgpmclpe04.mclc_delegacion delegacion ON solicitud.cve_delegacion = delegacion.cve_delegacion ");
        sb.append("LEFT JOIN mgpmclpe04.mclc_tipo_credito tipoCredito ON tipoCredito.cve_tipo_credito = prestamo.cve_tipo_credito LEFT JOIN mgpmclpe04.mclc_entidad_financiera entidadFinanciera ");
        sb.append("ON solicitud.cve_entidad_financiera = entidadFinanciera.cve_entidad_financiera LEFT JOIN mgpmclpe04.mclt_persona promotor ON promotor.cve_personal_ef = solicitud.cve_promotor ");
        sb.append("LEFT JOIN mgpmclpe04.mclc_estado_solicitud estadoSolicitud ON solicitud.cve_estado_solicitud = estadoSolicitud.cve_estado_solicitud WHERE ");

        if (request.getModel().getFolio() != null && !request.getModel().getFolio().isEmpty())
            sb.append("solicitud.num_folio_solicitud = '").append(request.getModel().getFolio()).append("'").append(" AND ");

        if (request.getModel().getNss() != null && !request.getModel().getNss().isEmpty())
            sb.append("solicitud.num_nss = '").append(request.getModel().getNss()).append("'").append(" AND ");

        if (request.getModel().getEstadoSolicitud() != null)
            sb.append("solicitud.cve_estado_solicitud = ").append(request.getModel().getEstadoSolicitud().getTipo())
                    .append(" AND ");
        else
            sb.append("solicitud.cve_estado_solicitud in (").append(obtenerEstatus(request.getModel().getFlagRol()))
                    .append(") AND ");


        if (request.getModel().getCvePromotor() != null)
            sb.append("solicitud.cve_promotor = ").append(request.getModel().getCvePromotor()).append(" AND ");

        if (request.getModel().getInicio() != null && request.getModel().getFin() != null) {
            sb.append("solicitud.fec_vigencia_folio >= to_date('")
                    .append(format.format(this.obtenerFechaHora(request.getModel().getInicio(), 0)))
                    .append("','dd/mm/yyyy hh24:mi:ss') AND solicitud.fec_vigencia_folio <= ").append("to_date('");
            sb.append(
                    format.format(this.obtenerFechaHora(request.getModel().getFin(), 23))
            ).append("','dd/mm/yyyy hh24:mi:ss') AND ");
        }

        if (existenPrestamosPorLiquidar)
            sb.append("solicitud.cve_solicitud in (" + this.buscarPrestamosMontoPorLiquidar(request) + ") AND ");
        else if (!request.getModel().getFlagRol().equals(5) && !request.getModel().getFlagRol().equals(6))
            sb.append("solicitud.cve_entidad_financiera = ").append(request.getModel().getCveEntidadFinanciera()).append(" AND ");


        sb.append("solicitud.fec_registro_baja is null ORDER BY solicitud.num_folio_solicitud ASC");
        return sb.toString();
    }

    private static String obtenerEstatus(Integer perfil) {
        List<Long> listaEstados2 = obtenerListEstatusPorPerfil(perfil);
        StringBuilder sb = new StringBuilder();
        for (Long estatus : listaEstados2) {
            sb.append(estatus).append(",");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public static List<Long> obtenerListEstatusPorPerfil(Integer perfil) {

        List<Long> listaEstados = new ArrayList<>();
        /*
            PERFILES
            2.AdminEF con convenio,
            3.Promotor,
            4.Operador EF,
            5.Administrador IMSS,
            6. Operador IMSS,
            10.AdminEF sin convenio,
         */

        switch (perfil) {
            case 2:
                // AdminEF con convenio, total 18
                /*
                    SE AGREGARON
                    7. Préstamo suspendido
                    8. Préstamo en recuperación
                    9. Baja por liquidación anticipada
                    13. Baja por improcedencia
                    (INC162098-MSIM-29842)
                    18/01/2024
                 */
                listaEstados.add(TipoEstadoSolicitudEnum.INICIADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.AUTORIZADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.CANCELADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_RECUPERACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_ANTICIPADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_COMPRA_CARTERA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_TOTAL.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_DEFUNCION_IRRECUPERABLE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_IMPROCEDENCIA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMOS_SUSPENSION_REANUDADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_OTORGADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_ERROR_SPES.getTipo());
                break;
            case 3:
                // Personal operativo
                listaEstados.add(TipoEstadoSolicitudEnum.INICIADO.getTipo());
                break;
            case 4:
                // Operador EF
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.AUTORIZADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.CANCELADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_RECUPERACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_ANTICIPADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_COMPRA_CARTERA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_TOTAL.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_DEFUNCION_IRRECUPERABLE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_IMPROCEDENCIA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMOS_SUSPENSION_REANUDADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_OTORGADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_ERROR_SPES.getTipo());
                break;
            case 5:
                // Administrador IMSS
                listaEstados.add(TipoEstadoSolicitudEnum.INICIADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.AUTORIZADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.CANCELADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_COMPRA_CARTERA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_TOTAL.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_DEFUNCION_IRRECUPERABLE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMOS_SUSPENSION_REANUDADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_OTORGADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_ERROR_SPES.getTipo());
                break;
            case 6:
                // Operador IMSS
                listaEstados.add(TipoEstadoSolicitudEnum.INICIADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.AUTORIZADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.CANCELADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_RECUPERACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_ANTICIPADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_COMPRA_CARTERA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_LIQUIDACION_TOTAL.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_DEFUNCION_IRRECUPERABLE.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.BAJA_IMPROCEDENCIA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.POR_AUTORIZAR_RENOVACION.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMOS_SUSPENSION_REANUDADA.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_OTORGADO.getTipo());
                listaEstados.add(TipoEstadoSolicitudEnum.PRESTAMO_ERROR_SPES.getTipo());
                break;
            case 10:
                // AdminEF sin convenio
                listaEstados.add(TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR.getTipo());
                break;
        }
        return listaEstados;
    }

    private Date obtenerFechaHora(Date fechaFin, Integer valor) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaFin);
        if (valor.equals(0)) {
            calendar.add(Calendar.HOUR_OF_DAY, Constantes.HORA_00);
            calendar.add(Calendar.MINUTE, Constantes.HORA_00);
            calendar.add(Calendar.SECOND, Constantes.HORA_00);
        } else {
            calendar.add(Calendar.HOUR_OF_DAY, Constantes.HORA_23);
            calendar.add(Calendar.MINUTE, Constantes.MINUTO_59);
            calendar.add(Calendar.SECOND, Constantes.SEGUNDO_59);
        }
        return calendar.getTime();
    }

}
