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
public class CorteNominaByNumPeriodoNominaSpecification extends BaseSpecification<MclcCalendarioNomina> {

    private final String numPeriodoNomina;

    public CorteNominaByNumPeriodoNominaSpecification(String numPeriodoNomina) {
        log.info("ERPE CorteNominaByNumPeriodoNominaSpecification  numPeriodoNomina:" +numPeriodoNomina);
        this.numPeriodoNomina = numPeriodoNomina;
    }

    @Override
    public Predicate toPredicate(Root<MclcCalendarioNomina> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
      Path<String> cadena = root.get(MclcCalendarioNomina_.NUM_PERIODO_NOMINA);
      return cb.equal(cadena , this.numPeriodoNomina);
    }
}
