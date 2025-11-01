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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud1;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud1_;

/**
 *
 * @author edgar.arenas
 */
public class SolicitudByFolio1Specification extends BaseSpecification<McltSolicitud1> {

  private final String folio;

  public SolicitudByFolio1Specification(String folio) {
    this.folio = folio;
  }

  @Override
  public Predicate toPredicate(Root<McltSolicitud1> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
    return cb.equal(root.get(McltSolicitud1_.numFolioSolicitud), this.folio);
  }
}
