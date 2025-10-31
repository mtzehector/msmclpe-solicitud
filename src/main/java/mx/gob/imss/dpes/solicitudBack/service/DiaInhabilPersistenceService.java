package mx.gob.imss.dpes.solicitudBack.service;

import lombok.Setter;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil;
import mx.gob.imss.dpes.solicitudBack.model.DiaInhabilRequest;
import mx.gob.imss.dpes.solicitudBack.repository.DiaInhabilByRangoSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.MclcCalDiaInhabilRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class DiaInhabilPersistenceService extends BaseCRUDService<MclcCalDiaInhabil, MclcCalDiaInhabil, Long, Long> {

  @Autowired
  @Setter
  private MclcCalDiaInhabilRepository repository;

  public List<Date> load(DiaInhabilRequest request) {
    Collection<BaseSpecification> constraints = new ArrayList<>();
    try {
      constraints.add(new DiaInhabilByRangoSpecification(request.getFecInicio(), request.getFecFin()));
      List<MclcCalDiaInhabil> diasInhabiles = load(constraints);

      List<Date> fecInhabiles = new ArrayList<>();
      for (MclcCalDiaInhabil diaInhabil : diasInhabiles) {
        fecInhabiles.add(diaInhabil.getDiaInhabil());
      }

      return fecInhabiles;
    } catch (DateTimeParseException dtpe) {
      log.log( Level.SEVERE, null,  dtpe );
      return null;
    }
  }

  @Override
  public JpaSpecificationExecutor<MclcCalDiaInhabil> getRepository() {
    return repository;
  }

  @Override
  public JpaRepository<MclcCalDiaInhabil, Long> getJpaRepository() {
    return repository;
  }
}
