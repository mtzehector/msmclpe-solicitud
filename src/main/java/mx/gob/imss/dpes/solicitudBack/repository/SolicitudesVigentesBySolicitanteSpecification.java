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
import mx.gob.imss.dpes.solicitudBack.model.SolicitudRequestModel;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author antonio
 */
public class SolicitudesVigentesBySolicitanteSpecification extends BaseSpecification<McltSolicitud> {

  private final SolicitudRequestModel solicitudRequestModel;

  public SolicitudesVigentesBySolicitanteSpecification(SolicitudRequestModel solicitudRequestModel) {
    this.solicitudRequestModel = solicitudRequestModel;
  }

  @Override
  public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq,
          CriteriaBuilder cb) {
    return  cb.and( cb.equal(root.get(McltSolicitud_.NSS), this.solicitudRequestModel.getNss() ),
            cb.isNotNull(root.get(McltSolicitud_.NUM_FOLIO_SOLICITUD)),
            cb.equal(root.get(McltSolicitud_.grupoFamiliar), this.solicitudRequestModel.getGrupoFamiliar() ),
            cb.or(root.get(McltSolicitud_.CVE_ESTADO_SOLICITUD).in(this.solicitudRequestModel.getEstados() ) ,
            cb.and(cb.equal(root.get(McltSolicitud_.CVE_ESTADO_SOLICITUD), 3),
                   cb.or(cb.equal(root.get(McltSolicitud_.IND_SI_PR_ESTATUS), 0 ),
                           cb.isNull(root.get(McltSolicitud_.IND_SI_PR_ESTATUS)))
            )
            ));
  }

}
