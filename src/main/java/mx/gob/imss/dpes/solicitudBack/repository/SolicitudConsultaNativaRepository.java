package mx.gob.imss.dpes.solicitudBack.repository;

import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.solicitudBack.exception.SolicitudConsultaNativaRepositoryException;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class SolicitudConsultaNativaRepository {
    protected final transient Logger log = Logger.getLogger( getClass().getName() );

    @PersistenceContext
    private EntityManager em;

    public int obtenerConteoDeSolicitudesPorCURPPensionado(String curp) throws BusinessException {
        try {
            Query consulta = em.createNativeQuery("SELECT COUNT(cve_solicitud) FROM mgpmclpe04.mclt_solicitud " +
                    "WHERE cve_curp = :curp");
            consulta.setParameter("curp", curp);

            return ((Number) consulta.getSingleResult()).intValue();
        } catch (Exception e) {
            log.log(Level.SEVERE,
                    "SolicitudConsultaNativaRepository.obtenerConteoDeSolicitudesPorCURPPensionado - " +
                            "curp = {0}, exception = {1}", new Object[] {curp, e});
            throw new SolicitudConsultaNativaRepositoryException(
                    SolicitudConsultaNativaRepositoryException.ERROR_DE_LECTURA_DE_BD);
        }
    }

}
