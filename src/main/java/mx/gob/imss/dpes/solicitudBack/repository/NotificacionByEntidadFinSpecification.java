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
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion_;

/**
 *
 * @author edgar.arenas
 */
public class NotificacionByEntidadFinSpecification extends BaseSpecification<McltNotificacion>{
    
     private final Long cveEntidadFinanciera;

    public NotificacionByEntidadFinSpecification(Long cveEntidadFinanciera) {
        this.cveEntidadFinanciera = cveEntidadFinanciera;
    }

    @Override
    public Predicate toPredicate(Root<McltNotificacion> root, CriteriaQuery<?> cq,
            CriteriaBuilder cb) {

        return cb.and(
                cb.equal(root.get(McltNotificacion_.CVE_ENTIDAD_FINANCIERA), this.cveEntidadFinanciera));

    }
}
