package mx.gob.imss.dpes.solicitudBack.model;

import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.model.BaseModel;

import java.math.BigDecimal;
import java.util.Objects;

public class ReportePorCuentaContable extends BaseModel {

    @Getter
    @Setter
    private BigDecimal ID;

    @Getter
    @Setter
    private BigDecimal NUMEROPROVEEDOR;

    @Getter
    @Setter
    private String RAZONSOCIAL;

    @Getter
    @Setter
    private String NOMBRECOMERCIAL;

    @Getter
    @Setter
    private BigDecimal RETENCION_NACIONAL;

    @Getter
    @Setter
    private BigDecimal COSTO_ADMINISTRATIVO;

    @Getter
    @Setter
    private BigDecimal IVA_COSTO_ADMINISTRATIVO;

    @Getter
    @Setter
    private BigDecimal PERMISO_ITINERANTE;

    @Getter
    @Setter
    private BigDecimal IVA_PERMISO_ITINERANTE;

    @Getter
    @Setter
    private BigDecimal IMPORTE_FALLECIDOS;

    @Getter
    @Setter
    private BigDecimal NETO_PAGAR;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportePorCuentaContable that = (ReportePorCuentaContable) o;
        return Objects.equals(ID, that.ID) && Objects.equals(NUMEROPROVEEDOR, that.NUMEROPROVEEDOR);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, NUMEROPROVEEDOR);
    }
}
