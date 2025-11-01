/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;



import java.util.Date;

import java.util.logging.Level;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina_;

/**
 *
 * @author salvador.pocteco
 */
public class CorteNominaByFechaSpecification extends BaseSpecification<MclcCalendarioNomina> {

    private final Date fechaBusqueda;

    public CorteNominaByFechaSpecification(Date fechaBusqueda) {
        
        log.log(Level.INFO, "Constructor fecha 2: {0}", fechaBusqueda);
        this.fechaBusqueda = fechaBusqueda;        
    }
    
      @Override
    public Predicate toPredicate(Root<MclcCalendarioNomina> root, CriteriaQuery<?> query, CriteriaBuilder cb) {               
        return cb.greaterThanOrEqualTo(root.<Date>get(MclcCalendarioNomina_.FEC_INICIO_CAPTURA), this.fechaBusqueda);
    
    }
    
}
