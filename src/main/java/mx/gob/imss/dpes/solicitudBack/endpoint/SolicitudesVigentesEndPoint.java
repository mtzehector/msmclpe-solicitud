/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.endpoint;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.interceptor.Interceptors;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.baseback.persistence.BaseSpecification;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.model.SolicitudRequestModel;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudesVigentesBySolicitanteSpecification;
import mx.gob.imss.dpes.solicitudBack.service.SolicitudesVigentesPersistenceService;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;

/**
 *
 * @author eduardo.loyo
 */
@ApplicationScoped
@Path("/solicitudesVigentes")
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudesVigentesEndPoint extends BaseGUIEndPoint<McltSolicitud, SolicitudRequestModel, McltSolicitud> {

    @Context
    private UriInfo uriInfo;

    @Inject
    private SolicitudesVigentesPersistenceService service;


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response load(SolicitudRequestModel solicitud) throws BusinessException {

     
        return Response.ok(service.findBySolicitante(solicitud)).build();
    }
}
