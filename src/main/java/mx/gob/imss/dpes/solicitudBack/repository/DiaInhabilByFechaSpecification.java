package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.Date;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil_;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;


public class DiaInhabilByFechaSpecification extends BaseSpecification<MclcCalDiaInhabil> {

  private final Date fecha;

  public DiaInhabilByFechaSpecification(Date fecha) {
    this.fecha = fecha;
  }

  @Override
  public Predicate toPredicate(Root<MclcCalDiaInhabil> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
    return cb.equal(root.get(MclcCalDiaInhabil_.diaInhabil), this.fecha);
  }
}
