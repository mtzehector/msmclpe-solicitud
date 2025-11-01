/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.Date;
import lombok.Setter;
import mx.gob.imss.dpes.solicitudBack.config.BaseTest;
import mx.gob.imss.dpes.solicitudBack.repository.MclcCalendarioNominaRepository;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author antonio
 */
public class CorteNominaServiceTest extends BaseTest{
  
  @Autowired @Setter
  private MclcCalendarioNominaRepository mclcCalendarioNominaRepository;
  
  @Test
  public void obtenerCalendario() {
    
    CorteNominaService service = new CorteNominaService();
    service.setMclcCalendarioNominaRepository(mclcCalendarioNominaRepository);
    
    service.consultaFechaCorte( new Date() );
    
    
  }
  
}
