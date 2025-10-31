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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud_;

/**
 *
 * @author Diego
 */
public class SolicitudByFechaVigenciaLESpecification extends BaseSpecification<McltSolicitud> {
  private final Date fecha;

  public SolicitudByFechaVigenciaLESpecification(Date fecha) {
    this.fecha = fecha;
  }

  @Override
  public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq,
          CriteriaBuilder cb) {     
      return cb.lessThanOrEqualTo(root.get(McltSolicitud_.fecVigenciaFolio), this.fecha);

    }
}
