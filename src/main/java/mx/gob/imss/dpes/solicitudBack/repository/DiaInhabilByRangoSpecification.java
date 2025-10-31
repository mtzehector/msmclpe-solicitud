package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil_;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.Date;

public class DiaInhabilByRangoSpecification extends BaseSpecification<MclcCalDiaInhabil> {

  private final Date fecInicio;
  private final Date fecFin;

  public DiaInhabilByRangoSpecification(Date fecInicio, Date fecFin) {
    this.fecInicio = fecInicio;
    this.fecFin = fecFin;
  }

  @Override
  public Predicate toPredicate(Root<MclcCalDiaInhabil> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
    return cb.between(root.get(MclcCalDiaInhabil_.diaInhabil), this.fecInicio, this.fecFin);
  }
}
