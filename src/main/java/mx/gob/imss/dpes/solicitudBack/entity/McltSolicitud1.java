/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;
import mx.gob.imss.dpes.support.config.CustomDateDeserializer;
import mx.gob.imss.dpes.support.config.CustomDateSerializer;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

/**
 *
 * @author edgar.arenas
 */
@Entity
@Table(name = "MCLT_SOLICITUD")
public class McltSolicitud1 extends LogicDeletedEntity<Long>{

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @GeneratedValue(generator = "SEQ_GEN_SOLICITUD")
    @GenericGenerator(
            name = "SEQ_GEN_SOLICITUD",
            strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                @Parameter(name = "sequence_name", value = "MCLS_SOLICITUD")
                ,
        @Parameter(name = "initial_value", value = "1")
                ,
        @Parameter(name = "increment_size", value = "1")
            }
    )
    @Column(name = "CVE_SOLICITUD")
    @Getter
    @Setter
    private Long id;
    @Size(max = 13)
    @Column(name = "NUM_FOLIO_SOLICITUD")
    @Getter
    @Setter
    private String numFolioSolicitud;
    @Column(name = "FEC_VIGENCIA_FOLIO")
    @Temporal(TemporalType.TIMESTAMP)
    @Getter
    @Setter
    @JsonDeserialize( using = CustomDateDeserializer.class )
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecVigenciaFolio;
    @Column(name = "CVE_CURP")
    @Getter
    @Setter
    private String curp;
    @Column(name = "NUM_NSS")
    @Getter
    @Setter
    private String nss;
    @Column(name = "CVE_GRUPO_FAMILIAR")
    @Getter
    @Setter
    private String grupoFamiliar;
    @Column(name = "CVE_DELEGACION")
    @Getter
    @Setter
    private String delegacion;
    @Column(name = "CVE_SUBDELEGACION")
    @Getter
    @Setter
    private String subDelegacion;
    @Column(name="REF_TRABAJADOR")
    @Getter
    @Setter
    private String refTrabajador; 
    @Column(name = "CVE_ENTIDAD_FEDERATIVA")
    @Getter @Setter
    private Long cveEntidadFederativa;
    @Column(name = "MOTIVO_BAJA_SOLICITUD")
    @Getter @Setter
    private String motivoBajaSolicitud;
    @Column(name = "CVE_ESTADO_SOLICITUD")
    @Getter @Setter
     private Long cveEstadoSolicitud;
    @Column(name = "CVE_ORIGEN_SOLICITUD")
    @Getter @Setter
    private Long cveOrigenSolicitud;
   
    @Column(name = "IND_SIPRE_STATUS")
    @Getter
    @Setter
    private Long indSIPREStatus;
    
    @Column(name = "FEC_SIPRE_MODIFICA")
    @Temporal(TemporalType.TIMESTAMP)
    @Getter
    @Setter
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecSIPREModifica;
 

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof McltSolicitud1)) {
            return false;
        }
        McltSolicitud1 other = (McltSolicitud1) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

  
    
}
