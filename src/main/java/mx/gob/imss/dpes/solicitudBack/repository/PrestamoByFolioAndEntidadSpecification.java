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
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamo_;

/**
 *
 * @author antonio
 */
public class PrestamoByFolioAndEntidadSpecification extends BaseSpecification<McltPrestamo> {

  private final String folio;
  private final Long entidadFinanciera;
  
  public PrestamoByFolioAndEntidadSpecification(String folio, Long entidadFinanciera) {
    this.folio = folio;
    this.entidadFinanciera = entidadFinanciera;
  }
  
//  @Override
//  public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
//    return cb.equal(root.get(McltSolicitud_.numFolioSolicitud), this.folio);
//  }

    @Override
    public Predicate toPredicate(Root<McltPrestamo> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
        return cb.and(cb.equal(root.get(McltPrestamo_.cveSolicitud).get("numFolioSolicitud"),folio)
                ,cb.equal(root.get(McltPrestamo_.cveCondicionOferta).get("cveEntidadFinanciera"),entidadFinanciera));
         
    }

}
