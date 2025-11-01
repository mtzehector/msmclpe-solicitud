/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.math.BigDecimal;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

/**
 *
 * @author edgar.arenas
 */
@Component
public class NotificacionHomeRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    public NotificacionHomeRepository() {
    
    }
    
     public Integer getNotificacionHomeOperadorEF(Long cveSubTipoNotificacion, Long cveEntidadFinanciera) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                " SELECT COUNT(CVE_SUB_TIPO_NOTIFICACION) "
                + " FROM MCLT_NOTIFICACION "
                + " WHERE CVE_SUB_TIPO_NOTIFICACION = ?1 "
                + " AND CVE_ENTIDAD_FINANCIERA = ?2 ")
                .setParameter(1, cveSubTipoNotificacion)
                .setParameter(2, cveEntidadFinanciera)
                .unwrap(org.hibernate.Query.class).uniqueResult();
      
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
     
     public Integer getEstadoNotificacionHomeOperadorEF(Long cveEstadoNotificacion, Long cveEntidadFinanciera) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                " SELECT COUNT(CVE_ESTADO_NOTIFICACION) "
                + " FROM MCLT_NOTIFICACION "
                + " WHERE CVE_ESTADO_NOTIFICACION = ?1 "
                + " AND CVE_ENTIDAD_FINANCIERA = ?2 ")
                .setParameter(1, cveEstadoNotificacion)
                .setParameter(2, cveEntidadFinanciera)
                .unwrap(org.hibernate.Query.class).uniqueResult();
      
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
     
     public Integer getNotificacionHomeOperadorIMSS(Long cveSubTipoNotificacion) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                " SELECT COUNT(CVE_SUB_TIPO_NOTIFICACION) "
                + " FROM MCLT_NOTIFICACION "
                + " WHERE CVE_SUB_TIPO_NOTIFICACION = ?1 ")
                .setParameter(1, cveSubTipoNotificacion)
                .unwrap(org.hibernate.Query.class).uniqueResult();
      
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
     
    public Integer getEstadoNotificacionHomeOperadorIMSS(Long cveEstadoNotificacion) {
        
        BigDecimal sol = (BigDecimal) entityManager.createNativeQuery(
                " SELECT COUNT(CVE_ESTADO_NOTIFICACION) "
                + " FROM MCLT_NOTIFICACION "
                + " WHERE CVE_ESTADO_NOTIFICACION = ?1 ")
                .setParameter(1, cveEstadoNotificacion)
                .unwrap(org.hibernate.Query.class).uniqueResult();
      
        if(sol.toString().equals("0")){
            sol = new BigDecimal(0);
        }
        return sol.intValue();
    }
}
