/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.Date;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.PageRequestModel;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudOEFRequest;
import mx.gob.imss.dpes.solicitudBack.config.BaseTest;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudRepository;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author Diego Velazquez
 */
public class SolicitudOperadorEFServiceTest  extends BaseTest{
    
  @Autowired
  SolicitudRepository repository;
    
    @Test
    public void testSomeMethod() throws BusinessException {

        SolicitudOEFService service = new SolicitudOEFService();

        service.setSolicitudRepository(repository);
        SolicitudOEFRequest request = new SolicitudOEFRequest();
        request.setFin( new Date() );
        
        PageRequestModel<SolicitudOEFRequest> pr = new PageRequestModel<>();
        pr.setPage(1);
        pr.setModel(request);

        System.out.println(service.obtenerSolicitudes(pr));

    }
}
