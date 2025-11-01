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
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud_;

/**
 *
 * @author juanf.barragan
 */
public class SolicitudesByCveSolicitud extends BaseSpecification<McltSolicitud>{

    private List<List<Long>> solicitudes = new ArrayList<>();
    
    public SolicitudesByCveSolicitud(List<List<Long>> solicitud){
        this.solicitudes = solicitud;
    }
    
    @Override
    public Predicate toPredicate(Root<McltSolicitud> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
        List<Predicate> listaCriterior = new ArrayList<Predicate>();
        for(List<Long> lis : solicitudes){
            listaCriterior.add(root.get(McltSolicitud_.id).in(lis));
        }
        
        if (listaCriterior.size() == 1){
            return root.get(McltSolicitud_.id).in(solicitudes.get(0));
        }else{
            Predicate[] arrayPredicados = listaCriterior.toArray(new Predicate[0]);
            return cb.or(arrayPredicados);
        }
                
        
        //return root.get(McltSolicitud_.id).in(solicitudes);
    }
    
}
