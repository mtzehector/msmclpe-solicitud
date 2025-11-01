package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.model.ReportePorCuentaContable;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Repository
public class ReporteEFPorCuentaContableRepository {

    @PersistenceContext
    private EntityManager em;

    private String obtenerConsultaSQL(){
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("entidad_financiera.cve_entidad_financiera as id,");
        sb.append("entidad_financiera.numero_proveedor as numeroproveedor,");
        sb.append("entidad_financiera.nom_razon_social as razonsocial,");
        sb.append("entidad_financiera.nom_comercial as nombrecomercial,");
        sb.append("NVL(SUM(importe_pagados),0) as retencion_nacional,");
        sb.append("ROUND(NVL(SUM(porcentaje_costo_admin),0),2) as costo_administrativo,");
        sb.append("ROUND(NVL(SUM(iva_costo_admin),0),2) as iva_costo_administrativo,");
        sb.append("ROUND(NVL(SUM(porcentaje_permiso_itinerante),0),2) as permiso_itinerante,");
        sb.append("ROUND(NVL(SUM(iva_permiso_itinerante),0),2) as iva_permiso_itinerante,");
        sb.append("NVL(SUM(importe_fallecidos),0) as importe_fallecidos,");
        //sb.append("NVL(SUM(resumen.neto_pagar),0) as neto_pagar ");
        sb.append("(NVL(SUM(importe_pagados),0) - ROUND(NVL(SUM(porcentaje_costo_admin),0),2) - ROUND(NVL(SUM(iva_costo_admin),0),2) - ROUND(NVL(SUM(porcentaje_permiso_itinerante),0),2) - ROUND(NVL(SUM(iva_permiso_itinerante),0),2) - NVL(SUM(importe_fallecidos),0)) as neto_pagar ");
        sb.append("FROM mgpmclpe04.mclt_resumen_conciliacion resumen ");
        sb.append("INNER JOIN mgpmclpe04.mclc_entidad_financiera entidad_financiera ");
        sb.append("ON entidad_financiera.cve_entidad_financiera_sipre = resumen.cve_entidad_financiera_sipre ");
        sb.append("WHERE entidad_financiera.cve_entidad_financiera in (:entidades) AND resumen.periodo = :periodo ");
        sb.append("GROUP BY ");
        sb.append("entidad_financiera.cve_entidad_financiera,");
        sb.append("entidad_financiera.numero_proveedor,");
        sb.append("entidad_financiera.nom_razon_social,");
        sb.append("entidad_financiera.nom_comercial");
        return sb.toString();
    }

    public List<ReportePorCuentaContable> ejecutarConsulta(List<Long> entidades, String periodo) throws Exception {
        try{
            Query query = em.createNativeQuery(this.obtenerConsultaSQL());
            query.setParameter("entidades", entidades);
            query.setParameter("periodo", periodo);
            return query.unwrap(org.hibernate.Query.class)
                    .setResultTransformer(
                                Transformers.aliasToBean(ReportePorCuentaContable.class
                            )).getResultList();
        }catch (Exception e){
            throw e;
        }

    }

}
