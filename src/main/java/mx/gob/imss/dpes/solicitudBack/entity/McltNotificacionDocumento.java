/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

/**
 *
 * @author edgar.arenas
 */
@Table(name = "MCLT_DOCUMENTO_NOTIFICACION")
@Entity
public class McltNotificacionDocumento extends LogicDeletedEntity<Long> {
    
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "CVE_DOCUMENTO_NOTIFIACION")
    @GeneratedValue(generator = "SEQ_GEN_DOCUMENTO_NOTIFICACION")
    @GenericGenerator(
            name = "SEQ_GEN_DOCUMENTO_NOTIFICACION",
            strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                @Parameter(name = "sequence_name", value = "MCLS_DOCUMENTO_NOTIFICACION")
                ,
        @Parameter(name = "initial_value", value = "1")
                ,
        @Parameter(name = "increment_size", value = "1")
            }
    )
    @Getter @Setter
    private Long id;
    
    @NotNull
    @Column(name = "CVE_NOTIFICACION")
    @Getter @Setter
    private Long cveNotificacion;
    
    @NotNull
    @Column(name = "CVE_DOCUMENTO")
    @Getter @Setter
    private Long cveDocumento;
    
    @NotNull
    @Column(name = "CVE_TIPO_DOCUMENTO")
    @Getter @Setter
    private Long cveTipoDocumento;
        
    @Column(name = "REF_DOC_BOVEDA")
    @Getter @Setter
    private String referenciaBoveda;
    
    @Column(name = "NOMBRE_DOCUMENTO")
    @Getter @Setter
    private String nombreDocNotificacion;
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof McltNotificacionDocumento)) {
            return false;
        }
        McltNotificacionDocumento other = (McltNotificacionDocumento) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    
}
