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
public class SolicitudByFolioEntidadFinSpecification extends BaseSpecification<McltSolicitud>{
    
  private final String folio;
  private final Long cveEntidadFinanciera;
  private final Long cvePromotor;

  public SolicitudByFolioEntidadFinSpecification(String folio, Long cveEntidadFinanciera, Long cvePromotor) {
    this.folio = folio;
    this.cveEntidadFinanciera = cveEntidadFinanciera;
    this.cvePromotor = cvePromotor;
  }

   @Override
    public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
        return cb.and(cb.equal(root.get(McltSolicitud_.numFolioSolicitud), this.folio)
                ,cb.equal(root.get(McltSolicitud_.cveEntidadFinanciera),this.cveEntidadFinanciera),
                cb.equal(root.get(McltSolicitud_.cvePromotor), this.cvePromotor));
         
    }
}
