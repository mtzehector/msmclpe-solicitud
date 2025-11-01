/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.List;
import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltPrestamo_2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author eduardo.loyo
 */
public interface Prestamo_2Repository extends JpaRepository<McltPrestamo_2, Long>,
        JpaSpecificationExecutor<McltPrestamo_2> {

    @Query(value = "select * from MCLT_PRESTAMO where cve_prestamo in ("
            + "select cve_prestamo from mclt_notificacion_prestamo where cve_notificacion=:cve_notificacion"
            + ")",
            nativeQuery = true)
    List<McltPrestamo_2> consultarByCveNotificacion(
            @Param(value = "cve_notificacion") long cve_notificacion);
}
