package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MclcCalDiaInhabilRepository extends JpaRepository<MclcCalDiaInhabil, Long>,
  JpaSpecificationExecutor<MclcCalDiaInhabil> {

}
