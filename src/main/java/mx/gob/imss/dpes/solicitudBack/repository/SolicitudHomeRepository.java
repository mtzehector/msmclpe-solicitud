/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.math.BigDecimal;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import mx.gob.imss.dpes.interfaces.userdata.model.UserData;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Component;

/**
 *
 * @author edgar.arenas
 */
@Component
public class SolicitudHomeRepository {
    
    protected final transient Logger log = Logger.getLogger(getClass().getName());
    @PersistenceContext
    private EntityManager entityManager;
    
    public SolicitudHomeRepository() {
    
    }
    
    public Integer getSolicitudHomePromotor(Long cvePromotor, Long cveEstado) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                " SELECT COUNT(num_folio_solicitud) "
                + " FROM MCLT_SOLICITUD solicitud"
                + " WHERE solicitud.cve_promotor = ?1 "
                + " AND solicitud.cve_estado_solicitud = ?2 ")
                .setParameter(1, cvePromotor)
                .setParameter(2, cveEstado)
                .unwrap(org.hibernate.Query.class).uniqueResult();
      
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
    
    public Integer getSolicitudHomeAdminEF(Long cveEntidadFinanciera, Long cveEstado) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                " SELECT COUNT(num_folio_solicitud) "
                + " FROM MCLT_SOLICITUD solicitud"
                + " WHERE solicitud.cve_entidad_financiera = ?1 "
                + " AND solicitud.cve_estado_solicitud = ?2 ")
                .setParameter(1, cveEntidadFinanciera)
                .setParameter(2, cveEstado)
                .unwrap(org.hibernate.Query.class).uniqueResult();
       
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
    
    public Integer getSolicitudHomeAdminEFMontoLiquidar(Long cveEntidadFinanciera, Long cveEstado) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                "SELECT COUNT(*) "
                +"FROM (SELECT * "
                +"FROM mclt_prestamo_recuperacion mpr "
                +"WHERE mpr.cve_solicitud in (SELECT ms.cve_solicitud "
                +"FROM mclt_solicitud ms "
                +"WHERE ms.cve_estado_solicitud = ?1) "
                +"AND mpr.monto_actualizado = 0) recu "
                +"WHERE recu.num_entidad_financiera = (SELECT mef.cve_entidad_financiera_sipre "
                +"FROM mclc_entidad_financiera mef "
                +"WHERE mef.cve_entidad_financiera = ?2)")
                
                .setParameter(1, cveEstado)
                .setParameter(2, cveEntidadFinanciera)
                .unwrap(org.hibernate.Query.class).uniqueResult();
       
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
}
