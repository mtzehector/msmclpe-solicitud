/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.util.logging.Level;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.ServiceStatusEnum;
import mx.gob.imss.dpes.solicitudBack.entity.McltControlFolio;
import mx.gob.imss.dpes.solicitudBack.exception.ControlEndpointException;
import mx.gob.imss.dpes.solicitudBack.service.ControlFolioPersistenceService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author eduardo.loyo
 */
@ApplicationScoped
@Path("/numerocontrol")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class ControFolioEndPoint extends BaseGUIEndPoint<McltControlFolio, McltControlFolio, McltControlFolio> {

    @Context
    private UriInfo uriInfo;

    @Inject
    private ControlFolioPersistenceService service;
    /**
     * inserta segun año y delegación, si encuentra considencia devuelve entidad con consecutivo mas 1
     * si no crea nueva entidad con consecutivo en uno
     * @param folio
     * @return
     * @throws BusinessException 
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response create(McltControlFolio folio) {
        try {
            Message<McltControlFolio> execute =
                service.execute(new Message<McltControlFolio>(folio));

            return toResponse(execute);
        } catch(Exception e) {
            log.log(Level.SEVERE, "ERROR ControFolioEndPoint.create - [" + folio + "]", e);
        }
        return toResponse(new Message(null, ServiceStatusEnum.EXCEPCION,
            new ControlEndpointException(ControlEndpointException.ERROR_DESCONOCIDO_EN_EL_SERVICIO),null));
    }
    /**
     * 
     * @param folio
     * @return 
     */
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response update(McltControlFolio folio) {
        try {
            if (folio.getId() != null) {
                Message<McltControlFolio> execute
                        = service.execute(new Message<McltControlFolio>(folio));
                return toResponse(execute);
            }
            return Response.notModified().build();
        } catch (Exception e) {
            log.log(Level.SEVERE, "ERROR ControFolioEndPoint.update - [" + folio + "]", e);
            return Response.serverError().build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getControlFolio(@PathParam("id") Long id) {
        return Response.ok(uriInfo.getAbsolutePath()).entity(service.findOne(id)).build();
    }
}
