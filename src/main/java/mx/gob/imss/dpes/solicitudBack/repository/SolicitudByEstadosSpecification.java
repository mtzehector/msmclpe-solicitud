/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud_;

/**
 *
 * @author Diego
 */
public class SolicitudByEstadosSpecification extends BaseSpecification<McltSolicitud> {
  private final List<Long> estados = new ArrayList<>();

  public SolicitudByEstadosSpecification(TipoEstadoSolicitudEnum... estados) {
    for(TipoEstadoSolicitudEnum estado : estados){
      this.estados.add( estado.getTipo() );
    }
    
  }

  @Override
  public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq,
          CriteriaBuilder cb) {     
      return root.get( McltSolicitud_.cveEstadoSolicitud).in(estados);

    }
}
