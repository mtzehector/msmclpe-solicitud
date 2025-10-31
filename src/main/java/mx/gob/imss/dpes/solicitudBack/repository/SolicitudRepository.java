package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.List;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface SolicitudRepository extends JpaRepository<McltSolicitud, Long>,
        JpaSpecificationExecutor<McltSolicitud> {

    @Transactional
    @Modifying
    @Query(value = "update MCLT_SOLICITUD set "
            + "cve_promotor=null,cve_estado_solicitud=15 where "
            + "cve_promotor=:cve_promotor and "
            + "cve_estado_solicitud=:cve_estado_solicitud and "
            + "cve_entidad_financiera=:cve_entidad_financiera",
            nativeQuery = true)
    void updateSolicitudAsignarPromotorPorPromotorYEstadoEspecifico(
            @Param(value = "cve_promotor") long cve_promotor,
            @Param(value = "cve_estado_solicitud") long cve_estado_solicitud,
            @Param(value = "cve_entidad_financiera") long cve_entidad_financiera);

    McltSolicitud findByNumFolioSolicitudAndCveEntidadFinanciera(String numSolicitud, Long cveEntidadFinanciera);

    @Query(value = "select * from MCLT_SOLICITUD where cve_solicitud in ("
            + "select cve_solicitud from mclt_prestamo where cve_prestamo in ("
            + "select cve_prestamo from mclt_notificacion_prestamo where cve_notificacion=:cve_notificacion"
            + "))",
            nativeQuery = true)
    List<McltSolicitud> consultarByCveNotificacion(
            @Param(value = "cve_notificacion") long cve_notificacion);

    boolean existsByCurpAndCveEstadoSolicitudIdIn(String curp, List<Long> ids);

    boolean existsByNssAndCveEstadoSolicitudIdIn(String nss, List<Long> ids);

}
