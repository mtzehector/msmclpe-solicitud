/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.solicitudBack.model.CorteNominaRequest;
import mx.gob.imss.dpes.solicitudBack.service.CorteNominaService;

/**
 *
 * @author eduardo.loyo
 */
@ApplicationScoped
@Path("/obtener")
public class PeriodoNominaEndPoint extends BaseGUIEndPoint<MclcCalendarioNomina, MclcCalendarioNomina, MclcCalendarioNomina> {

    @Inject
    private CorteNominaService corteNominaService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/periodonomina")
    public Response getPeriodoNomina(CorteNominaRequest corteNominaRequest) {
//    return toResponse(new Message<LocalDate>(service.getFechaVigencia(request)));
        Message<MclcCalendarioNomina> response = corteNominaService.consultaFechaCorte(new Message<>(corteNominaRequest));

        return toResponse(response);
    }

    

}
