package mx.gob.imss.dpes.solicitudBack.validation;

import mx.gob.imss.dpes.interfaces.entidadfinanciera.model.ConciliacionRequest;

import javax.enterprise.context.RequestScoped;

@RequestScoped
public class ValidaReporteEFPorCuentaContable {

    public boolean validaRequest(ConciliacionRequest req){

        if (req == null)
            return false;

        if (req.getArregloIdEntidadFinanciera() == null || req.getArregloIdEntidadFinanciera().length == 0)
            return false;

        if (req.getPeriodo() == null || req.getPeriodo().isEmpty())
            return false;

        return true;
    }

}
