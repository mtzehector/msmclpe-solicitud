package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.time.LocalDate;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalDiaInhabil;
import mx.gob.imss.dpes.solicitudBack.model.DiaInhabilRequest;
import mx.gob.imss.dpes.solicitudBack.service.DiaInhabilPersistenceService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import java.util.Date;
import javax.ws.rs.GET;
import mx.gob.imss.dpes.solicitudBack.entity.MclcCalendarioNomina;
import mx.gob.imss.dpes.solicitudBack.service.CalculaVigenciaService;
import mx.gob.imss.dpes.solicitudBack.service.CorteNominaService;

@ApplicationScoped
@Path("/inhabiles")
public class DiaInhabilEndPoint extends BaseGUIEndPoint<MclcCalDiaInhabil, MclcCalDiaInhabil, MclcCalDiaInhabil> {

    @Context
    private UriInfo uriInfo;

    @Inject
    private DiaInhabilPersistenceService service;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response load(DiaInhabilRequest request) throws BusinessException {
        return Response.ok(service.load(request)).build();
    }

    @Inject
    private CorteNominaService corteNominaService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/vigencia")
    public Response getFechaVigencia(DiaInhabilRequest request) {

        Date fecIni = request.getFecInicio();

        MclcCalendarioNomina fechaResp = corteNominaService.consultaFechaCorte(fecIni);

        return toResponse(new Message<Date>(fechaResp.getFecDescuento()));
    }

    @Inject
    private CalculaVigenciaService calculaVigenciaService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/vigencia2")
    public Response getFechaVigencia2(DiaInhabilRequest request) {

        return toResponse(new Message<DiaInhabilRequest>(calculaVigenciaService.calculaVigencia(request)));
    }

    @GET
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/diasInhabiles")
    public Response getDiasInhabiles() throws BusinessException {
        return Response.ok(calculaVigenciaService.getDiasInhabiles()).build();
    }

}
