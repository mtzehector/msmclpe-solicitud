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
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoRecuperacion;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud_;

/**
 *
 * @author juanf.barragan
 */
public class SolicitudesbySolicitudOrigenEstadoSpecification extends BaseSpecification<McltSolicitud>{
    
    private List<List<Long>> solicitudes = new ArrayList<>();
    private final Long origen = 1L;
    private final Long origenProm = 4L;
    private final Long estado = 5L;

    public SolicitudesbySolicitudOrigenEstadoSpecification(List<List<Long>> solicitudes) {
        this.solicitudes = solicitudes;
    }
    
    @Override
    public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
        List<Predicate> listaCriterior = new ArrayList<Predicate>();
        for(List<Long> lis : solicitudes){
            listaCriterior.add(root.get(McltSolicitud_.id).in(lis));
        }
        
        List<Predicate> listaCriteriorSec = new ArrayList<Predicate>();
        
        listaCriteriorSec.add(cb.equal(root.get(McltSolicitud_.CVE_ORIGEN_SOLICITUD), this.origen));
        listaCriteriorSec.add(cb.equal(root.get(McltSolicitud_.CVE_ORIGEN_SOLICITUD), this.origenProm));
        Predicate[] arrayPredicadosProm = listaCriteriorSec.toArray(new Predicate[0]);
        
        if (listaCriterior.size()>0 && listaCriterior.size() > 1){
            Predicate[] arrayPredicados = listaCriterior.toArray(new Predicate[0]);
            return cb.and(cb.or(arrayPredicadosProm), cb.equal(root.get(McltSolicitud_.CVE_ESTADO_SOLICITUD), this.estado), 
                        cb.or(arrayPredicados)); 
        }
        
        return cb.and(cb.or(arrayPredicadosProm), cb.equal(root.get(McltSolicitud_.CVE_ESTADO_SOLICITUD), this.estado), 
                        root.get(McltSolicitud_.ID).in(this.solicitudes.get(0)));
    }
    
}
