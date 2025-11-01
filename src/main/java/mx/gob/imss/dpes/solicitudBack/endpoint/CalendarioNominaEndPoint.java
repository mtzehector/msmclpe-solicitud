/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.text.SimpleDateFormat;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.solicitudBack.model.CorteNominaRequest;
import mx.gob.imss.dpes.solicitudBack.model.DiaInhabilRequest;
import mx.gob.imss.dpes.solicitudBack.service.CalculaVigenciaService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 *
 * @author salvador.pocteco
 */
@ApplicationScoped
@Path("/calendarioNomina")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class CalendarioNominaEndPoint extends BaseGUIEndPoint<BaseModel, MclcCalendarioNomina, BaseModel> {

    @Inject
    private CalculaVigenciaService service;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaCorteNomina(DiaInhabilRequest request) {
        log.log(Level.INFO, ">>>solicitudBack consultaCorteNomina request= {0}", request);

        return toResponse(new Message<>(service.calculaFecPago(request)));
    }

    @POST
    @Path("/fechas-para-documento")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaCorteNominaParaDocumento(DiaInhabilRequest request) {

        log.log(Level.INFO, ">>>solicitudBack consultaCorteNomina request= {0}", request);

        Message<DiaInhabilRequest> m1 = new Message<>(service.calculaFecPago(request));

        Calendar calendar = Calendar.getInstance();
        String numPeriodoNominaAux = m1.getPayload().getNumPeriodoNomina().toString();
        log.log(Level.INFO, "numPeriodoNomina: {0}", numPeriodoNominaAux);
        String year = numPeriodoNominaAux.substring(0, 4);
        String month = numPeriodoNominaAux.substring(4, 6);
        log.log(Level.INFO, "year: {0}", year);
        log.log(Level.INFO, "month: {0}", month);
        Date date = new Date();
        date.setYear(Integer.parseInt(year));
        date.setMonth((Integer.parseInt(month) - 1));
        log.log(Level.INFO, "Fecha date.getYear(): {0}", date.getYear());
        log.log(Level.INFO, "Fecha: {0}", date);
        calendar.setTime(date);

        log.log(Level.INFO, ">>>solicitudBack calendar.getTime 1()= {0}", calendar.getTime());
        calendar.add(Calendar.MONTH, 1);
        log.log(Level.INFO, ">>>solicitudBack calendar.getTime 2()= {0}", calendar.getTime());

        String numPeriodoNomina="";
        log.log(Level.INFO, ">>>solicitudBack numPeriodoNomina: {0}", numPeriodoNomina);

        String pattern = "MM";
        SimpleDateFormat simpleDateFormatMonth = new SimpleDateFormat(pattern);
        numPeriodoNomina =  calendar.getTime().getYear() + simpleDateFormatMonth.format(calendar.getTime());
        log.log(Level.INFO, ">>>solicitudBack numPeriodoNomina= {0}", numPeriodoNomina);

        Message<MclcCalendarioNomina> m2 = new Message<>(service.calculaPeriodoNomina(numPeriodoNomina));

        Map<String, Object> mapResponse = new HashMap<>();

        mapResponse.put("periodoNominaDelPrestamo", m1.getPayload());
        mapResponse.put("periodoNominaPosteriorAlPrestamo", m2.getPayload());

        return Response.accepted(mapResponse).build();

    }
}
