package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.entity.McltPrestamoInsumoTa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PrestamoInsumoTaRepository extends
        JpaRepository<McltPrestamoInsumoTa, Long>, JpaSpecificationExecutor<McltPrestamoInsumoTa> {
    McltPrestamoInsumoTa findByCveSolicitud(Long cveSolicitud);
}
