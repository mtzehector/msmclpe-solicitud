package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.interfaces.solicitud.model.Conciliacion;
import mx.gob.imss.dpes.solicitudBack.exception.ConciliacionException;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Component
public class ConciliacionRepository {

    @PersistenceContext
    private EntityManager em;


    public String buscarCasosRecuperadosPorNomina(){
        StringBuilder sb = new StringBuilder();
/*
        sb.append("select solicitud.num_nss as nss,solicitud.cve_grupo_familiar as grupofamiliar,nvl(descuento.cve_delegacion, 0) as cvedelegacion,nvl(solicitud.num_folio_solicitud, 0) as numerofolio,");
        sb.append("prestamo.imp_total_pagar as totalpagar,nvl(descuento.imp_saldo_pendiente, 0) as saldopendiente,prestamo.imp_descuento_nomina as descuentonomina,pita.plazo as plazo,nvl(descuento.num_mensualidad, 0) as numeromensualidad,");
        sb.append("nvl(descuento.desc_concepto, 0) as concepto,nvl(descuento.imp_recuperado, 0) as importerecuperado from mgpmclpe04.mclt_solicitud solicitud inner join mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("on (solicitud.cve_entidad_financiera = entidad_financiera.cve_entidad_financiera) inner join mgpmclpe04.mclt_prestamo prestamo on (solicitud.cve_solicitud = prestamo.cve_solicitud) ");
        sb.append("inner join mgpmclpe04.mclt_prestamo_insumo_ta pita on (solicitud.cve_solicitud = pita.cve_solicitud) inner join mgpmclpe04.mclt_descuento descuento on (");
        sb.append("solicitud.cve_grupo_familiar = descuento.cve_grupo_familiar and solicitud.num_nss = descuento.num_nss and entidad_financiera.cve_entidad_financiera_sipre = descuento.cve_entidad_financiera_sipre ");
        sb.append("and descuento.id_movimiento = 'DA') where entidad_financiera.cve_entidad_financiera = :cveEntidadFinanciera and descuento.periodo = :periodo ");
        sb.append("order by solicitud.cve_solicitud");
*/
        sb.append("select ");
        sb.append("descuento.num_nss as nss, ");
        sb.append("descuento.cve_grupo_familiar as grupofamiliar, ");
        sb.append("descuento.cve_delegacion as cvedelegacion, ");
        sb.append("descuento.num_contrato as numerofolio, ");
        sb.append("nvl(descuento.imp_monto_sol, 0) as totalpagar, ");
        sb.append("nvl(descuento.imp_saldo_pendiente, 0) as saldopendiente, ");
        sb.append("nvl(descuento.imp_descuento_nomina, 0) as descuentonomina, ");
        sb.append("nvl(descuento.num_meses, 0) as plazo, ");
        sb.append("nvl(descuento.num_mensualidad, 0) as numeromensualidad, ");
        sb.append("descuento.desc_concepto as concepto, ");
        sb.append("nvl(descuento.imp_recuperado, 0) as importerecuperado ");
        sb.append("from  ");
        sb.append("mgpmclpe04.mclt_descuento descuento ");
        sb.append("inner join mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("on (descuento.cve_entidad_financiera_sipre = entidad_financiera.cve_entidad_financiera_sipre) ");
        sb.append("where ");
        sb.append("entidad_financiera.cve_entidad_financiera = :cveEntidadFinanciera ");
        sb.append("and descuento.periodo = :periodo ");
        sb.append("and descuento.id_movimiento = 'DA' ");
        sb.append("order by descuento.num_contrato ASC, descuento.num_nss ASC ");
        return sb.toString();
    }

    public String buscarCasosNoRecuperadosPorNomina(){
        StringBuilder sb = new StringBuilder();
/*
        sb.append("select solicitud.num_nss as nss,solicitud.cve_grupo_familiar as grupofamiliar,nvl(descuento.cve_delegacion, 0) as cvedelegacion,nvl(solicitud.num_folio_solicitud, 0) as numerofolio,");
        sb.append("prestamo.imp_total_pagar as totalpagar,nvl(descuento.imp_saldo_pendiente, 0) as saldopendiente,nvl(prestamo.imp_descuento_nomina, 0) as descuentonomina,nvl(pita.plazo, 0) as plazo,");
        sb.append("nvl(descuento.num_mensualidad, 0) as numeromensualidad,nvl(descuento.cve_rechazo_spes, 0) as cverechazospes from mgpmclpe04.mclt_solicitud solicitud inner join mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("on (solicitud.cve_entidad_financiera = entidad_financiera.cve_entidad_financiera) inner join mgpmclpe04.mclt_prestamo prestamo ");
        sb.append("on (solicitud.cve_solicitud = prestamo.cve_solicitud) inner join mgpmclpe04.mclt_prestamo_insumo_ta pita on (solicitud.cve_solicitud = pita.cve_solicitud) ");
        sb.append("left join mgpmclpe04.mclt_descuento descuento on solicitud.num_nss = descuento.num_nss and solicitud.cve_grupo_familiar = descuento.cve_grupo_familiar ");
        sb.append("and entidad_financiera.cve_entidad_financiera_sipre = descuento.cve_entidad_financiera_sipre and descuento.id_movimiento = 'NA' ");
        sb.append("where entidad_financiera.cve_entidad_financiera = :cveEntidadFinanciera and descuento.periodo = :periodo ");
        sb.append("order by solicitud.cve_solicitud");
*/
        sb.append("select ");
        sb.append("descuento.num_nss as nss, ");
        sb.append("descuento.cve_grupo_familiar as grupofamiliar, ");
        sb.append("descuento.cve_delegacion as cvedelegacion, ");
        sb.append("descuento.num_contrato as numerofolio, ");
        sb.append("nvl(descuento.imp_monto_sol, 0) as totalpagar, ");
        sb.append("nvl(descuento.imp_saldo_pendiente_prestamo, 0) as saldopendiente, ");
        sb.append("nvl(descuento.imp_descuento_nomina, 0) as descuentonomina, ");
        sb.append("nvl(descuento.num_meses, 0) as plazo, ");
        sb.append("nvl(descuento.num_mensualidad, 0) as numeromensualidad, ");
        sb.append("nvl(ce.des_error, descuento.cve_rechazo_spes) as cverechazospes ");
        sb.append("from ");
        sb.append("mgpmclpe04.mclt_descuento descuento ");
        sb.append("inner join mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("on (descuento.cve_entidad_financiera_sipre = entidad_financiera.cve_entidad_financiera_sipre) ");
        sb.append("left outer join mgpmclpe04.mclc_codigo_error ce ");
        sb.append("on (descuento.cve_rechazo_spes = ce.id_codigo_error) ");
        sb.append("where entidad_financiera.cve_entidad_financiera = :cveEntidadFinanciera ");
        sb.append("and descuento.periodo = :periodo ");
        sb.append("and descuento.id_movimiento = 'NA' ");
        sb.append("order by descuento.num_contrato ASC, descuento.num_nss ASC ");
        return sb.toString();
    }

    public String buscarCasosDefuncionPorNomina(){
        StringBuilder sb = new StringBuilder();
/*

        sb.append("select solicitud.num_nss as nss,solicitud.cve_grupo_familiar as grupofamiliar,nvl(descuento.cve_delegacion, 0) as cvedelegacion,nvl(solicitud.num_folio_solicitud, 0) as numerofolio,");
        sb.append("prestamo.imp_total_pagar as totalpagar,nvl(descuento.imp_saldo_pendiente, 0) as saldopendiente,nvl(prestamo.imp_descuento_nomina, 0) as descuentonomina,nvl(pita.plazo, 0) as plazo,");
        sb.append("nvl(descuento.num_mensualidad, 0) as numeromensualidad,nvl(descuento.imp_recuperado, 0) as importerecuperado from mgpmclpe04.mclt_solicitud solicitud inner join mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("on (solicitud.cve_entidad_financiera = entidad_financiera.cve_entidad_financiera) inner join mgpmclpe04.mclt_prestamo prestamo ");
        sb.append("on (solicitud.cve_solicitud = prestamo.cve_solicitud) inner join mgpmclpe04.mclt_prestamo_insumo_ta pita on (solicitud.cve_solicitud = pita.cve_solicitud) ");
        sb.append("left join mgpmclpe04.mclt_descuento descuento on solicitud.num_nss = descuento.num_nss and solicitud.cve_grupo_familiar = descuento.cve_grupo_familiar ");
        sb.append("and entidad_financiera.cve_entidad_financiera_sipre = descuento.cve_entidad_financiera_sipre and descuento.id_movimiento = 'FA' ");
        sb.append("where entidad_financiera.cve_entidad_financiera = :cveEntidadFinanciera and descuento.periodo = :periodo ");
        sb.append("order by solicitud.cve_solicitud");
*/
        sb.append("select ");
        sb.append("descuento.num_nss as nss, ");
        sb.append("descuento.cve_grupo_familiar as grupofamiliar, ");
        sb.append("descuento.cve_delegacion as cvedelegacion, ");
        sb.append("descuento.num_contrato as numerofolio, ");
        sb.append("nvl(descuento.imp_monto_sol, 0) as totalpagar, ");
        sb.append("nvl(descuento.imp_saldo_pendiente_prestamo, 0) as saldopendiente, ");
        sb.append("nvl(descuento.imp_descuento_nomina, 0) as descuentonomina, ");
        sb.append("nvl(descuento.num_meses, 0) as plazo, ");
        sb.append("nvl(descuento.num_mensualidad, 0) as numeromensualidad, ");
        sb.append("nvl(descuento.imp_recuperado, 0) as importerecuperado ");
        sb.append("from ");
        sb.append("mgpmclpe04.mclt_descuento descuento ");
        sb.append("inner join mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("on (descuento.cve_entidad_financiera_sipre = entidad_financiera.cve_entidad_financiera_sipre) ");
        sb.append("where entidad_financiera.cve_entidad_financiera = :cveEntidadFinanciera ");
        sb.append("and descuento.periodo = :periodo ");
        sb.append("and descuento.id_movimiento = 'FA' ");
        sb.append("order by descuento.num_contrato ASC, descuento.num_nss ASC ");
        return sb.toString();
    }

    public List<Conciliacion> ejecutarConsulta(String querySQL, Long cveEntidadFinanciera, String periodo) throws BusinessException {
        Query query = em.createNativeQuery(querySQL);
        query.setParameter("cveEntidadFinanciera", cveEntidadFinanciera);
        query.setParameter("periodo", periodo);
        try{
            return query.unwrap(org.hibernate.Query.class)
                    .setResultTransformer(Transformers.aliasToBean(Conciliacion.class))
                    .getResultList();
        }catch (Exception e){
            throw new ConciliacionException(ConciliacionException.ERROR_AL_EJECUTAR_CONSULTA);
        }

    }


}
