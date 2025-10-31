/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 *
 * @author edgar.arenas
 */
@Component
public class NotificacionRepository {
    
    @PersistenceContext
    private EntityManager entityManager;

    /*
    public String getFolioNotificacion() {
        
        String fol = (String) entityManager.createNativeQuery(
                " SELECT MAX(REF_FOLIO_NOTIFICACION) "
                + " FROM MCLT_NOTIFICACION")
                .unwrap(org.hibernate.Query.class).uniqueResult();
      
        if(fol == null){
            fol = "";
        }
        return fol;
    }
    */

    public String getFolioNotificacion() {

        BigDecimal fol = (BigDecimal) entityManager.createNativeQuery(
                        "SELECT mgpmclpe04.mcls_notificacion_folio.nextval FROM dual")
                .unwrap(org.hibernate.Query.class).uniqueResult();

        if(fol == null)
            return "";
        else
            return fol.toString();
    }
  
}
