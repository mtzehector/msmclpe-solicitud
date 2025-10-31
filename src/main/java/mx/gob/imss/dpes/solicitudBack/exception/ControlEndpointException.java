package mx.gob.imss.dpes.solicitudBack.exception;

import mx.gob.imss.dpes.common.exception.BusinessException;

public class ControlEndpointException extends BusinessException {

    public final static String ERROR_DESCONOCIDO_EN_EL_SERVICIO = "err003";
    public final static String ERROR_DE_LECTURA_DE_BD = "err006";

    public ControlEndpointException(String messageKey) {
        super(messageKey);
    }
}
