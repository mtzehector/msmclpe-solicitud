/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoRecuperacion;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoRecuperacion_;
import org.springframework.data.domain.Sort;

/**
 *
 * @author juanf.barragan
 */
public class PrecuperacionByEFSpecification extends BaseSpecification<McltPrestamoRecuperacion>{

    private final Long numEntidadFinanciera;
    private final Long actualizado =0L;
    private final Date fecAlta;

    public PrecuperacionByEFSpecification(Long numEntidadFinanciera, Date fec) {
        this.numEntidadFinanciera = numEntidadFinanciera;
        this.fecAlta = fec;

    }
    
    
    
    
    @Override
    public Predicate toPredicate(Root<McltPrestamoRecuperacion> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
        cq.orderBy(cb.asc(root.get(McltPrestamoRecuperacion_.ID)));
        return cb.and(cb.equal(root.get(McltPrestamoRecuperacion_.numEntidadFinanciera), this.numEntidadFinanciera), cb.equal(root.get(McltPrestamoRecuperacion_.montoActualizado), this.actualizado),
                        cb.greaterThan(root.<Date>get("altaRegistro"), fecAlta));
    }
    
    
}
