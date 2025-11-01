/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author salvador.pocteco
 */
public interface MclcCalendarioNominaRepository extends JpaRepository<MclcCalendarioNomina, Long>,
  JpaSpecificationExecutor<MclcCalendarioNomina> {

}