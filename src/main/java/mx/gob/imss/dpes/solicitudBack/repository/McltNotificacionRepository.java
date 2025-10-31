/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.repository;

import java.util.List;
import mx.gob.imss.dpes.solicitudBack.entity.McltNotificacion;
import mx.gob.imss.dpes.solicitudBack.entity.relacionated.McltNotificacion_2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author eduardo.loyo
 */
public interface McltNotificacionRepository extends  JpaRepository<McltNotificacion, Long>,
        JpaSpecificationExecutor<McltNotificacion>{
    
    @Query(value = "select * from mclt_notificacion n"
             + " inner join mclt_notificacion_prestamo np on n.CVE_NOTIFICACION = np.CVE_NOTIFICACION"
             + " inner join mclt_prestamo p on p.cve_prestamo = np.cve_prestamo"
             + " inner join mclt_solicitud s on s.cve_solicitud = p.cve_solicitud"
             + " where s.num_folio_solicitud =:num_folio_solicitud" 
             + " and s.cve_entidad_financiera =:cve_entidad_financiera order by n.REF_FOLIO_NOTIFICACION desc",
            nativeQuery = true)
    List<McltNotificacion> getNotificacionByFolioAndEF(
            @Param(value = "num_folio_solicitud") String num_folio_solicitud,
            @Param(value = "cve_entidad_financiera") long cve_entidad_financiera);
    
     @Query(value = "select * from mclt_notificacion n"
             + " inner join mclt_notificacion_prestamo np on n.CVE_NOTIFICACION = np.CVE_NOTIFICACION"
             + " inner join mclt_prestamo p on p.cve_prestamo = np.cve_prestamo"
             + " inner join mclt_solicitud s on s.cve_solicitud = p.cve_solicitud"
             + " where s.num_folio_solicitud =:num_folio_solicitud" 
             + " order by n.REF_FOLIO_NOTIFICACION desc",
            nativeQuery = true)
    List<McltNotificacion> getNotificacionByFolio(
            @Param(value = "num_folio_solicitud") String num_folio_solicitud);
    
     @Query(value = "select * from mclt_notificacion n"
             + " inner join mclt_notificacion_prestamo np on n.CVE_NOTIFICACION = np.CVE_NOTIFICACION"
             + " inner join mclt_prestamo p on p.cve_prestamo = np.cve_prestamo"
             + " inner join mclt_solicitud s on s.cve_solicitud = p.cve_solicitud"
             + " where s.num_nss =:num_nss" 
             + " and s.cve_entidad_financiera =:cve_entidad_financiera order by n.REF_FOLIO_NOTIFICACION desc",
            nativeQuery = true)
    List<McltNotificacion> getNotificacionByNSSAndEF(
            @Param(value = "num_nss") String num_nss,
            @Param(value = "cve_entidad_financiera") long cve_entidad_financiera);
    
     @Query(value = "select * from mclt_notificacion n"
             + " inner join mclt_notificacion_prestamo np on n.CVE_NOTIFICACION = np.CVE_NOTIFICACION"
             + " inner join mclt_prestamo p on p.cve_prestamo = np.cve_prestamo"
             + " inner join mclt_solicitud s on s.cve_solicitud = p.cve_solicitud"
             + " where s.num_nss =:num_nss" 
             + " order by n.REF_FOLIO_NOTIFICACION desc",
            nativeQuery = true)
    List<McltNotificacion> getNotificacionByNSS(
            @Param(value = "num_nss") String num_nss);
}
