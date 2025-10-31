/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.text.SimpleDateFormat;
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
 * @author juanf.barragan
 */
public class SolicitudesbyEstadoFechaSpecification extends BaseSpecification<McltSolicitud>{
    
    private final Long estado = 4L;
    private Date fecha;

    public SolicitudesbyEstadoFechaSpecification() {
        try {
            Date today = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String forma = sdf.format(today);
            fecha = sdf.parse(forma);
        } catch(Exception e){
            fecha = new Date();
        }
    }

    @Override
    public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
        return cb.and( cb.equal(root.get(McltSolicitud_.CVE_ESTADO_SOLICITUD), this.estado),
            cb.greaterThanOrEqualTo(root.<Date>get("actualizacionRegistro"), this.fecha));
    }
}
