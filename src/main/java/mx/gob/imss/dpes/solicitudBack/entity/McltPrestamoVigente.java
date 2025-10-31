/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;

/**
 *
 * @author eduardo.loyo
 */
@Entity
@Table(name = "MCLT_PRESTAMO")
public class McltPrestamoVigente extends LogicDeletedEntity<Long> {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "CVE_PRESTAMO")
    @Getter @Setter
    private Long id;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "IMP_MONTO_SOL")
    @Getter @Setter
    private BigDecimal impMontoSol;
    @Column(name = "IMP_DESCUENTO_NOMINA")
    @Getter @Setter
    private BigDecimal impDescuentoNomina;
    @Column(name = "IMP_TOTAL_PAGAR")
    @Getter @Setter
    private BigDecimal impTotalPagar;
    @Column(name = "FEC_PRIMER_DESCUENTO")
    @Temporal(TemporalType.TIMESTAMP)
    @Getter @Setter
    private Date fecPrimerDescuento;
    @Column(name = "NUM_PERIODO_NOMINA")
    @Getter @Setter
    private Integer numPeriodoNomina;
    @Size(max = 18)
    @Column(name = "REF_CUENTA_CLABE")
    @Getter @Setter
    private String refCuentaClabe;
   
    @JoinColumn(name = "CVE_CONDICION_OFERTA", referencedColumnName = "CVE_CONDICION_OFERTA")
    @ManyToOne
    @Getter @Setter
    private MclcCondicionOferta cveCondicionOferta;
    
    
    
    @Column(name = "CVE_SOLICITUD")
    @Getter @Setter
    private Long cveSolicitud;

     @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof McltPrestamoVigente)) {
            return false;
        }
        McltPrestamoVigente other = (McltPrestamoVigente) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }
    
}
