/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import lombok.Setter;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.solicitudBack.model.CorteNominaRequest;
import mx.gob.imss.dpes.solicitudBack.repository.CorteNominaByFecFinSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.CorteNominaByFecInicioSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.CorteNominaByNumPeriodoNominaSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.MclcCalendarioNominaRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author salvador.poctecos
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class CorteNominaService extends BaseCRUDService<MclcCalendarioNomina, MclcCalendarioNomina, Long, Long> {

    @Autowired
    @Setter
    private MclcCalendarioNominaRepository mclcCalendarioNominaRepository;

    @Override
    public JpaSpecificationExecutor<MclcCalendarioNomina> getRepository() {
        return mclcCalendarioNominaRepository;
    }

    @Override
    public JpaRepository<MclcCalendarioNomina, Long> getJpaRepository() {
        return mclcCalendarioNominaRepository;
    }

    public Message<MclcCalendarioNomina> consultaFechaCorte(Message<CorteNominaRequest> corteNominaRequest) {
        log.log(Level.INFO, "El request del calendario nomina es : {0}", corteNominaRequest.getPayload());

        Collection<BaseSpecification> constraints = new ArrayList<>();
        if (corteNominaRequest.getPayload().getFechaBusqueda() != null) {
            constraints.add(new CorteNominaByFecInicioSpecification(corteNominaRequest.getPayload().getFechaBusqueda()));
            constraints.add(new CorteNominaByFecFinSpecification(corteNominaRequest.getPayload().getFechaBusqueda()));
        }
        MclcCalendarioNomina mclcCalendarioNomina = findOne(constraints);

        return new Message<>(mclcCalendarioNomina);
    }

    public MclcCalendarioNomina consultaFechaCorte(Date fechaBusqueda) {
        log.info("ERPE  Fechabusqueda " + fechaBusqueda);
        Collection<BaseSpecification> constraints = new ArrayList<>();
        if (fechaBusqueda != null) {
            constraints.add(new CorteNominaByFecInicioSpecification(fechaBusqueda));
            constraints.add(new CorteNominaByFecFinSpecification(fechaBusqueda));
        }
        log.log(Level.INFO, "Fecha busqueda ::: {0}", fechaBusqueda);
        List<MclcCalendarioNomina> list = load(constraints);
        log.log(Level.INFO, "CalendarioNomina ::: {0}", list);
        MclcCalendarioNomina mclcCalendarioNomina = list.get(0);
        log.log(Level.INFO, "CalendarioNomina ::: {0}", mclcCalendarioNomina);
        log.log(Level.INFO, "Fecha localDate ::: {0}", mclcCalendarioNomina.getFecInicioEjecucion());

        //return mclcCalendarioNomina.getFecDescuento();
        return mclcCalendarioNomina;
    }

    public MclcCalendarioNomina consultaPeriodoNomina(String numPeriodoNomina) {
        log.info("JGV consultaPeriodoNomina numPeriodoNomina :" + numPeriodoNomina);
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new CorteNominaByNumPeriodoNominaSpecification(numPeriodoNomina));
        log.log(Level.INFO, "numPeriodoNomina busqueda : {0}", numPeriodoNomina);
        List<MclcCalendarioNomina> list = load(constraints);
        log.log(Level.INFO, "CalendarioNomina : {0}", list);
        MclcCalendarioNomina mclcCalendarioNomina = list.get(0);
        log.log(Level.INFO, "CalendarioNomina : {0}", mclcCalendarioNomina);

        return mclcCalendarioNomina;
    }

}
