/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import java.math.BigDecimal;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;

/**
 *
 * @author eduardo.loyo
 */
@Entity
@Table(name = "MCLC_CONDICION_OFERTA")
public class MclcCondicionOferta extends LogicDeletedEntity<Long> {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "CVE_CONDICION_OFERTA")
    @Getter @Setter
    private Long id;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "CVE_ENTIDAD_FINANCIERA")
    @Getter @Setter
    private long cveEntidadFinanciera;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "POR_TASA_ANUAL")
    @Getter @Setter
    private BigDecimal porTasaAnual;
    @Column(name = "POR_CAT")
    @Getter @Setter
    private BigDecimal porCat;
   
    @JoinColumn(name = "CVE_PLAZO", referencedColumnName = "CVE_PLAZO")
    @ManyToOne
    @Getter @Setter
    private MclcPlazo cvePlazo;
//    @OneToMany(mappedBy = "cveCondicionOferta")
//    private Collection<McltPrestamo> mcltPrestamoCollection;

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MclcCondicionOferta)) {
            return false;
        }
        MclcCondicionOferta other = (MclcCondicionOferta) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }
    
}
