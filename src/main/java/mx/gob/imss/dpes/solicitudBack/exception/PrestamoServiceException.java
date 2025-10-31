package mx.gob.imss.dpes.solicitudBack.exception;

import mx.gob.imss.dpes.common.exception.BusinessException;

public class PrestamoServiceException extends BusinessException {
    public final static String ERROR_DE_LECTURA_DE_BD = "err006";

    public PrestamoServiceException(String messageKey) {
        super(messageKey);
    }
}
