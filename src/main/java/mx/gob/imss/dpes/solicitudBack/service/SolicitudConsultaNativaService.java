package mx.gob.imss.dpes.solicitudBack.service;

import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.solicitudBack.repository.SolicitudConsultaNativaRepository;
import mx.gob.imss.dpes.support.config.CustomSpringBeanAutowiringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.interceptor.Interceptors;
import javax.ws.rs.ext.Provider;

@Provider
@Interceptors(CustomSpringBeanAutowiringInterceptor.class)
public class SolicitudConsultaNativaService {

    @Autowired
    private SolicitudConsultaNativaRepository repository;

    public int obtenerConteoDeSolicitudesPorCURPPensionado(String curp) throws BusinessException {
        return repository.obtenerConteoDeSolicitudesPorCURPPensionado(curp);
    }

}
