package mx.gob.imss.dpes.solicitudBack.entity;

import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "MCLT_PRESTAMO_INSUMO_TA")
public class McltPrestamoInsumoTa extends LogicDeletedEntity<Long> {

    @Id
    @Column(name = "CVE_PRESTAMO_INSUMOS_TA")
    @Getter
    @Setter
    private Long id;

    @Column(name = "HISTORICO")
    @Getter
    @Setter
    private Integer historico;

    @Column(name = "CVE_SOLICITUD")
    @Getter
    @Setter
    private Long cveSolicitud;

    @Column(name = "PLAZO")
    @Getter
    @Setter
    private Integer plazo;

    @Column(name = "CAT")
    @Getter
    @Setter
    private BigDecimal cat;

    @Column(name = "MONTO")
    @Getter
    @Setter
    private BigDecimal monto;

    @Column(name = "TOTAL_A_PAGAR")
    @Getter
    @Setter
    private BigDecimal totalPagar;

    @Column(name = "CVE_TIPO_SIMULACION")
    @Getter
    @Setter
    private Integer cveTipoSimulacion;

    @Column(name = "FOLIO_SIPRE")
    @Getter
    @Setter
    private String folioSipre;

    @Column(name = "DESC_MENSUAL")
    @Getter
    @Setter
    private BigDecimal descuentoMensual;

}
