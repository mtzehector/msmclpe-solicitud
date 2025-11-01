/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.entity.McltControlFolio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author Diego Velazquez
 */
public interface SesionRepository extends JpaRepository <McltControlFolio,  Long>,
    JpaSpecificationExecutor<McltControlFolio>{
    
    @Query(value="SElECT MCLS_SESION.NEXTVAL FROM DUAL",nativeQuery = true)   
     Long devuelveSesionPensionado();
}
