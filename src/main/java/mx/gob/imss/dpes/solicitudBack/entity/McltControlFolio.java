/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

/**
 *
 * @author eduardo.loyo
 */
@Entity
@Table(name = "MCLT_CONTROL_FOLIO")
public class McltControlFolio extends LogicDeletedEntity<Long> {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @GeneratedValue(generator = "SEQ_GEN_CONTROL_FOLIO")
    @GenericGenerator(
            name = "SEQ_GEN_CONTROL_FOLIO",
            strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                @Parameter(name = "sequence_name", value = "MCLS_CONTROL_FOLIO")
                ,
        @Parameter(name = "initial_value", value = "1")
                ,
        @Parameter(name = "increment_size", value = "1")
            }
    )
    @Column(name = "CVE_CONTROL_FOLIO")
    @Getter
    @Setter
    private Long id;
    @Size(max = 4)
    @Column(name = "NUM_ANIO")
    @Getter
    @Setter
    private String numAnio;
    @Size(max = 2)
    @Column(name = "NUM_MES")
    @Getter
    @Setter
    private String numMes;
    @Size(max = 2)
    @Column(name = "CVE_DELEGACION")
    @Getter
    @Setter
    private String delegacion;
    @Column(name = "NUM_CONSECUTIVO")
    @Getter
    @Setter
    private Integer numConsecutivo;
    
     @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }
    
    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof McltControlFolio)) {
            return false;
        }
        McltControlFolio other = (McltControlFolio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

}
