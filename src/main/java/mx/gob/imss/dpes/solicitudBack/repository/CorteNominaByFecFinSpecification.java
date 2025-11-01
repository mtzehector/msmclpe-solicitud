/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.Date;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina_;

/**
 *
 * @author salvador.pocteco
 */
public class CorteNominaByFecFinSpecification  extends BaseSpecification<MclcCalendarioNomina> {

    private final Date fechaBusqueda;

    public CorteNominaByFecFinSpecification(Date fechaBusqueda) {
        log.info ("ERPE CorteNominaByFecFinSpecification  fechaBusqueda" + fechaBusqueda);
        this.fechaBusqueda = fechaBusqueda;
    }

    @Override
    public Predicate toPredicate(Root<MclcCalendarioNomina> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
      Path<Date> date = root.get(MclcCalendarioNomina_.FEC_FIN_CAPTURA);

      return cb.or(cb.greaterThan(date, this.fechaBusqueda),cb.equal(date, this.fechaBusqueda));
    }
}
