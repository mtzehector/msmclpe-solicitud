package mx.gob.imss.dpes.solicitudBack.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import lombok.Setter;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.baseback.service.BaseCRUDService;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil;
import mx.gob.imss.dpes.solicitudBack.model.DiaInhabilRequest;
import mx.gob.imss.dpes.solicitudBack.repository.DiaInhabilByFechaSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.DiaInhabilByRangoSpecification;
import mx.gob.imss.dpes.solicitudBack.repository.MclcCalDiaInhabilRepository;
import mx.gob.imss.dpes.solicitudBack.rules.RN013Rules;
import mx.gob.imss.dpes.solicitudBack.rules.RN098Rules;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.inject.Inject;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.interfaces.bitacora.model.TareaAccion;
import mx.gob.imss.dpes.interfaces.solicitud.model.Solicitud;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.support.util.DateUtils;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class CalculaVigenciaService extends BaseCRUDService<MclcCalDiaInhabil, MclcCalDiaInhabil, Long, Long> {

    @Autowired
    @Setter
    private MclcCalDiaInhabilRepository repository;

    @Inject
    private CorteNominaService corteNominaService;

    static final int LAST_HOUR = 23;
    static final int LAST_MINUTE = 59;
    static final int LAST_SECOND = 59;
    static final int LAST_MILISECOND = 999;

    public DiaInhabilRequest calculaVigencia(DiaInhabilRequest request) {

        RN013Rules r = new RN013Rules();
        Date fechaInicio = request.getFecInicio();
        Integer diasInhabiles = null;
        MclcCalendarioNomina corteNomina = corteNominaService.consultaFechaCorte(request.getFecInicio());
        Date fechaVigencia;

        do {
            RN013Rules.Output o = r.apply(new RN013Rules().new Input(fechaInicio, corteNomina.getFecDescuento(), diasInhabiles));
            diasInhabiles = getDiaInhabilRango(fechaInicio, o.getFecFinVigencia());
            fechaVigencia = o.getFecFinVigencia();
            fechaInicio = fechaVigencia;
        } while (diasInhabiles > 0);

        request.setFecVigencia(setUltimateMomentOfDay(fechaVigencia));
        return request;
    }

    public Date calculaMaxVigenciaEstados(Solicitud solicitud) {

        List<MclcCalDiaInhabil> lstDiasInhabiles = this.getDiasInhabiles();
        List<Date> lstFecha = new ArrayList<>();

        for (MclcCalDiaInhabil di : lstDiasInhabiles) {
            lstFecha.add(di.getDiaInhabil());
        }

        log.log(Level.INFO, ">>>calculaMaxVigenciaEstados Dias inhabiles : {0}", lstFecha);

        Calendar calAux = Calendar.getInstance();
        Date fechaInicio = solicitud.getAltaRegistro();
        calAux.setTime(fechaInicio);
        Date fechaLimite = DateUtils.calcularFechaLimite(lstFecha, calAux, solicitud.getMaxHoursFechaVigencia());

        return fechaLimite;
    }

    public DiaInhabilRequest calculaFecPago(DiaInhabilRequest request) {

        RN098Rules r = new RN098Rules();
        Date fechaInicio = request.getFecInicio();
        Integer diasInhabiles = null;
        
        MclcCalendarioNomina calendarioNomina = corteNominaService.consultaFechaCorte(request.getFecInicio());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date1;
        try {
            date1 = sdf.parse(sdf.format(fechaInicio));

            Date date2 = sdf.parse(sdf.format(calendarioNomina.getFecDescuento()));

            if (date1.compareTo(date2) > 0) {
                calendarioNomina = corteNominaService.consultaFechaCorte(calendarioNomina.getFecDescuento());
            }

        } catch (ParseException ex) {
            Logger.getLogger(CalculaVigenciaService.class.getName()).log(Level.SEVERE, null, ex);
        }
        log.log(Level.INFO, ">>>solicitudBack CalculaVigenciaService.calculaFecPago  corteNomina= {0}", calendarioNomina);
        /*Date fecPago;

        do {
            RN098Rules.Output o = r.apply(new RN098Rules().new Input(fechaInicio, corteNomina, diasInhabiles));
            diasInhabiles = getDiaInhabilFecha(o.getFecDescNomina());
            fecPago = o.getFecDescNomina();
            fechaInicio = fecPago;
        } while (diasInhabiles > 0);
         */
        request.setFecDescNomina(calendarioNomina.getFecDescuento());
        request.setFecFin(calendarioNomina.getFecFinCaptura());
        request.setNumPeriodoNomina(calendarioNomina.getNumPeriodoNomina());
        log.log(Level.INFO, ">>>solicitudBack CalculaVigenciaService.calculaFecPago FecDescNomina= {0}", calendarioNomina);

        return request;
    }

    public Integer getDiaInhabilRango(Date fechaInicio, Date fechaFin) {
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new DiaInhabilByRangoSpecification(fechaInicio, fechaFin));
        return load(constraints).size();
    }

    public Integer getDiaInhabilFecha(Date fecha) {
        Collection<BaseSpecification> constraints = new ArrayList<>();
        constraints.add(new DiaInhabilByFechaSpecification(fecha));
        return load(constraints).size();
    }

    public Date setUltimateMomentOfDay(Date fecha) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, LAST_HOUR);
        cal.set(Calendar.MINUTE, LAST_MINUTE);
        cal.set(Calendar.SECOND, LAST_SECOND);
        cal.set(Calendar.MILLISECOND, LAST_MILISECOND);
        return cal.getTime();
    }

    public List<MclcCalDiaInhabil> getDiasInhabiles() {
        return repository.findAll();
    }

    @Override
    public JpaSpecificationExecutor<MclcCalDiaInhabil> getRepository() {
        return repository;
    }

    @Override
    public JpaRepository<MclcCalDiaInhabil, Long> getJpaRepository() {
        return repository;
    }

    public MclcCalendarioNomina calculaPeriodoNomina(String numPeriodoNomina) {

        MclcCalendarioNomina nomina = corteNominaService.consultaPeriodoNomina(numPeriodoNomina);
        log.log(Level.INFO, ">>>solicitudBack CalculaVigenciaService.calculaPeriodoNomina numPeriodoNomina= {0}", nomina);

        return nomina;
    }

}
