/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud_;

/**
 *
 * @author edgar.arenas
 */
public class SolicitudByPromotorSpecification extends BaseSpecification<McltSolicitud>{
    
  private final Long cvePromotor;

  public SolicitudByPromotorSpecification(Long cvePromotor) {
    this.cvePromotor = cvePromotor;
  }

  @Override
  public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
    return cb.equal(root.get(McltSolicitud_.cvePromotor), this.cvePromotor);
  }
}
