/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import mx.gob.imss.dpes.solicitudBack.entity.MclcEntidadFinanciera;

/**
 *
 * @author gabriel.rios
 */
public interface MclcEntidadFinancieraRepository
		extends JpaRepository<MclcEntidadFinanciera, Long>, JpaSpecificationExecutor<MclcEntidadFinanciera> {

	MclcEntidadFinanciera findById(Long id);
}
