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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;

/**
 *
 * @author Diego
 */
public class SolicitudByFechaRegistroLESpecification extends BaseSpecification<McltSolicitud> {
  private Date fecha;

  public SolicitudByFechaRegistroLESpecification(Date fecha) {
    this.fecha = fecha;
  }

  @Override
  public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq,
          CriteriaBuilder cb) {
      
      return cb.lessThanOrEqualTo(root.<Date>get("altaRegistro"), this.fecha);

    }
}
