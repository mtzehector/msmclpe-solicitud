/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author edgar.arenas
 */
public interface Solicitud1Repository extends JpaRepository<McltSolicitud1, Long>,
        JpaSpecificationExecutor<McltSolicitud1> {

}

