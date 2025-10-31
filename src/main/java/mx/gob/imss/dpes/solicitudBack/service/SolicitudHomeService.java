/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import java.util.logging.Logger;
import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.common.enums.TipoEstadoSolicitudEnum;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.interfaces.solicitud.model.SolicitudHome;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudHomeRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author edgar.arenas
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudHomeService {

  protected final transient Logger log = Logger.getLogger(getClass().getName());
  
  @Autowired
  private SolicitudHomeRepository dao;
    
  public Message<SolicitudHome> getSolicitudHome(SolicitudHome request) throws BusinessException {
       
      Integer sh = 0;
      SolicitudHome response = new SolicitudHome();
      for(Long l : request.getEstadosSolicitud()){      
          if(request.getCvePromotor() != null){//HOME PROMOTOR
              if(l == TipoEstadoSolicitudEnum.INICIADO.getTipo()){
                sh = dao.getSolicitudHomePromotor(request.getCvePromotor(), l);
                response.setSolIniciados(sh);
                break;
              }
          }else if(request.getCveEntidadFinanciera() != null){//HOME ADMIN EF
              if(l == TipoEstadoSolicitudEnum.POR_ASIGNAR_PROMOTOR.getTipo()){
                sh = dao.getSolicitudHomeAdminEF(request.getCveEntidadFinanciera(), l);
                response.setSolAsignarPromotor(sh);
              }else if(l == TipoEstadoSolicitudEnum.PENDIENTE_CARGA_COMPROBANTE.getTipo()){
                sh = dao.getSolicitudHomeAdminEF(request.getCveEntidadFinanciera(), l);
               response.setSolPendienteCargaCEP(sh);
              }else if(l == TipoEstadoSolicitudEnum.PENDIENTE_MONTO_LIQUIDAR.getTipo()){
                sh = dao.getSolicitudHomeAdminEFMontoLiquidar(request.getCveEntidadFinanciera(), l);
                response.setSolPendienteMontoLiq(sh);
              }else if(l == TipoEstadoSolicitudEnum.POR_AUTORIZAR.getTipo()){
                sh = dao.getSolicitudHomeAdminEF(request.getCveEntidadFinanciera(), l);
                response.setSolPorAutorizar(sh); 
              }
          }          
      }          
      return new Message<>(response);
    }
    
}
