/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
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
 * @author eduardo.loyo
 */
@Entity
@Table(name = "MCLT_NOTIFICACION")
public class McltNotificacion extends LogicDeletedEntity<Long> {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "CVE_NOTIFICACION")
    @GeneratedValue(generator = "SEQ_GEN_NOTIFICACION")
    @GenericGenerator(
            name = "SEQ_GEN_NOTIFICACION",
            strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                @Parameter(name = "sequence_name", value = "MCLS_NOTIFICACION"),
                @Parameter(name = "initial_value", value = "1"),
                @Parameter(name = "increment_size", value = "1")
            }
    )
    @Getter
    @Setter
    private Long id;
    @NotNull
    @Column(name = "CVE_TIPO_NOTIFICACION")
    @Getter
    @Setter
    private Short cveTipoNotificacion;
    @Size(max = 50)
    @Getter
    @Setter
    @Column(name = "REF_NOTIFICACION")
    private String descNotificacion;
    @Basic(optional = false)
    @NotNull
    @Getter
    @Setter
    @Column(name = "REF_FOLIO_NOTIFICACION")
    private String folioNotificacion;
    @Size(max = 250)
    @Column(name = "REF_REQUERIMIENTO")
    @Getter
    @Setter
    private String reqNotificacion;
    @Size(max = 250)
    @Column(name = "REF_RESOLUCION")
    @Getter
    @Setter
    private String resolucion;
    @Column(name = "FEC_VENCIMIENTO")
    @Temporal(TemporalType.TIMESTAMP)
    @Getter
    @Setter
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecVencimiento;
    @NotNull
    @Column(name = "CVE_SUB_TIPO_NOTIFICACION")
    @Getter
    @Setter
    private Short cveSubTipoNotificacion;
    @NotNull
    @Column(name = "CVE_ENTIDAD_FINANCIERA")
    @Getter
    @Setter
    private Long cveEntidadFinanciera;
    @NotNull
    @Column(name = "CVE_ESTADO_NOTIFICACION")
    @Getter
    @Setter
    private Long cveEstadoNotificacion;

//    @JoinColumn(name = "CVE_NOTIFICACION", referencedColumnName = "CVE_NOTIFICACION")
//    @OneToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
//    @Getter
//    @Setter
//    private List<McltNotificacionDocumento> McltNotificacionDocumento;

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof McltNotificacion)) {
            return false;
        }
        McltNotificacion other = (McltNotificacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

}
