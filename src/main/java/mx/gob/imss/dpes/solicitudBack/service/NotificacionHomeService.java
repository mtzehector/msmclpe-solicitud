/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.service;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.notificacion.model.NotificacionHome;
import mx.gob.imss.dpes.solicitudBack.repository.NotificacionHomeRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author edgar.arenas
 */
@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class NotificacionHomeService {

    @Autowired
    private NotificacionHomeRepository dao;

    public Message<NotificacionHome> getNotificacionHome(NotificacionHome request) throws BusinessException {

        Integer nh = 0;
        NotificacionHome response = new NotificacionHome();
        if (request.getCveEntidadFinanciera() != null) {
            for (Long i : request.getSubTiposNotificacion()) {
                switch (i.intValue()) {
                    case 1://Carta Liquidación
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoCartaLiq(nh);
                        break;
                    case 2://Condiciones del préstamo
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoCondPrestamo(nh);
                        break;
                    case 3://Descuentos en demasia
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoDesDemasia(nh);
                        break;
                    case 4://Otro Queja
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoOtroQueja(nh);
                        break;
                    case 5://Préstamo no reconocido
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoPrestamoNoRec(nh);
                        break;
                    case 6://Documentación
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoDocumentacion(nh);
                        break;
                    case 7://Información
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoInformacion(nh);
                        break;
                    case 8://Otro Requerimiento
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoOtroReq(nh);
                        break;
                    case 9://Otro Sanción
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoOtroSancion(nh);
                        break;
                    case 10://Suspensión de descuento
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoSuspencionDes(nh);
                        break;
                    case 11://Suspensión parcial temporal
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoSuspensionParcial(nh);
                        break;
                    case 12://Suspensión total temporal
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoSuspensionTotal(nh);
                        break;
                    case 13://Terminación anticipada
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoTermAnticipada(nh);
                        break;
                    case 14://Nuevo Conciliación
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoNuevoConc(nh);
                        break;
                    case 15://Nuevo Aviso
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoNuevoAviso(nh);
                        break;
                    case 16://Nuevo Comunicado
                        nh = dao.getNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                        response.setSubTipoNuevoComunicado(nh);
                        break;
                    default:
                        break;
                }
            }
            for(Long i : request.getEstadosNotificacion()){
              switch (i.intValue()) {
                  case 1://Registrada
                      nh = dao.getEstadoNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                      response.setEstadoNotifRegistradas(nh);
                      break;
                  case 3://Atendidas
                      nh = dao.getEstadoNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                      response.setEstadoNotifAtendidas(nh);
                      break;
                  case 7://Enviadas
                      nh = dao.getEstadoNotificacionHomeOperadorEF(i, request.getCveEntidadFinanciera());
                      response.setEstadoNotifEnviadas(nh);
                      break;
              }  
            }
        }else{
            for (Long i : request.getSubTiposNotificacion()) {
                switch (i.intValue()) {
                    case 1://Carta Liquidación
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoCartaLiq(nh);
                        break;
                    case 2://Condiciones del préstamo
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoCondPrestamo(nh);
                        break;
                    case 3://Descuentos en demasia
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoDesDemasia(nh);
                        break;
                    case 4://Otro Queja
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoOtroQueja(nh);
                        break;
                    case 5://Préstamo no reconocido
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoPrestamoNoRec(nh);
                        break;
                    case 6://Documentación
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoDocumentacion(nh);
                        break;
                    case 7://Información
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoInformacion(nh);
                        break;
                    case 8://Otro Requerimiento
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoOtroReq(nh);
                        break;
                    case 9://Otro Sanción
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoOtroSancion(nh);
                        break;
                    case 10://Suspensión de descuento
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoSuspencionDes(nh);
                        break;
                    case 11://Suspensión parcial temporal
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoSuspensionParcial(nh);
                        break;
                    case 12://Suspensión total temporal
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoSuspensionTotal(nh);
                        break;
                    case 13://Terminación anticipada
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoTermAnticipada(nh);
                        break;
                    case 14://Nuevo Conciliación
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoNuevoConc(nh);
                        break;
                    case 15://Nuevo Aviso
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoNuevoAviso(nh);
                        break;
                    case 16://Nuevo Comunicado
                        nh = dao.getNotificacionHomeOperadorIMSS(i);
                        response.setSubTipoNuevoComunicado(nh);
                        break;
                    default:
                        break;
                }
            }
            for(Long i : request.getEstadosNotificacion()){
              switch (i.intValue()) {
                  case 1://Registrada
                      nh = dao.getEstadoNotificacionHomeOperadorIMSS(i);
                      response.setEstadoNotifRegistradas(nh);
                      break;
                  case 3://Atendidas
                      nh = dao.getEstadoNotificacionHomeOperadorIMSS(i);
                      response.setEstadoNotifAtendidas(nh);
                      break;
                  case 7://Enviadas
                      nh = dao.getEstadoNotificacionHomeOperadorIMSS(i);
                      response.setEstadoNotifEnviadas(nh);
                      break;
              }  
            }
        }
         return new Message<>(response);
    }
}
