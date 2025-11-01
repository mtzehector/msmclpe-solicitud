package mx.gob.imss.dpes.solicitudBack.exception;

import mx.gob.imss.dpes.common.exception.BusinessException;

public class SolicitudConsultaNativaRepositoryException extends BusinessException {
    public final static String ERROR_DE_LECTURA_DE_BD = "err006";
    public SolicitudConsultaNativaRepositoryException(String messageKey) {
        super(messageKey);
    }
}
