/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.Date;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;

/**
 *
 * @author edgar.arenas
 */
public class NotificacionByFecRegFinSpecification extends BaseSpecification<McltNotificacion>{
    
     private final Date fechaRegFin;

    public NotificacionByFecRegFinSpecification(Date fechaRegFin) {
        this.fechaRegFin = fechaRegFin;
    }

    @Override
  public Predicate toPredicate(Root<McltNotificacion> root, CriteriaQuery<?> cq,
          CriteriaBuilder cb) {     
      return cb.lessThanOrEqualTo(root.<Date>get("altaRegistro"), this.fechaRegFin);

    }
    
}
