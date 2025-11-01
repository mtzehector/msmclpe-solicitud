/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltNotificacion_2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author eduardo.loyo
 */
public interface McltNotificacion_2Repository extends  JpaRepository<McltNotificacion_2, Long>,
        JpaSpecificationExecutor<McltNotificacion_2>{
    

}
