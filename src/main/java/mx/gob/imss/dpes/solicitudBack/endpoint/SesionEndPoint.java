/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.solicitudBack.service.ObtenerSesionService;

/**
 *
 * @author Diego Velazquez
 */
@ApplicationScoped
@Path("/obtenerSesion")
public class SesionEndPoint extends BaseGUIEndPoint<BaseModel, BaseModel, BaseModel>{
  @Context
    private UriInfo uriInfo;

    @Inject
    private ObtenerSesionService service;

    @GET
    public Response load() throws BusinessException {
      
        return toResponse(service.execute());
    }    
}
