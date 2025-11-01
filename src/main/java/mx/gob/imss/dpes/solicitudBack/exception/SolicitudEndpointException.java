package mx.gob.imss.dpes.solicitudBack.exception;

import mx.gob.imss.dpes.common.exception.BusinessException;

public class SolicitudEndpointException extends BusinessException {

    public final static String ERROR_DESCONOCIDO_EN_EL_SERVICIO = "err003";
    public final static String ERROR_SERVICIO_SOLICITUD_PERSISTENCE = "err008";
    public SolicitudEndpointException(String messageKey) {
        super(messageKey);
    }
}
