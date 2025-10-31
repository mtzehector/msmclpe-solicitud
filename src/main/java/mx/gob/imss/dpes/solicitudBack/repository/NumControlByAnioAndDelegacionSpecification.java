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
import mx.gob.imss.dpes.solicitudBack.entity.McltControlFolio;
import mx.gob.imss.dpes.solicitudBack.entity.McltControlFolio_;

/**
 *
 * @author antonio
 */
public class NumControlByAnioAndDelegacionSpecification extends BaseSpecification<McltControlFolio> {

  private final String anio;
  private final String delegacion;

  public NumControlByAnioAndDelegacionSpecification(String anio, String delegacion) {
    this.anio = anio;
    this.delegacion = delegacion;
  }

    @Override
    public Predicate toPredicate(Root<McltControlFolio> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        return cb.and(cb.equal(root.get(McltControlFolio_.numAnio), this.anio), cb.equal(root.get(McltControlFolio_.delegacion), this.delegacion));
    }

}
