/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity.relacionated;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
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
import mx.gob.imss.dpes.solicitudBack.entity.MclcEntidadFinanciera;
import mx.gob.imss.dpes.solicitudBack.entity.MclcEstadoSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.MclcOrigenSolicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltPersona;
import mx.gob.imss.dpes.support.config.CustomDateDeserializer;
import mx.gob.imss.dpes.support.config.CustomDateSerializer;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

/**
 *
 * @author eduardo.loyo
 */
@Entity
@Table(name = "MCLT_SOLICITUD")
public class McltSolicitud_2 extends LogicDeletedEntity<Long> {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @GeneratedValue(generator = "SEQ_GEN_SOLICITUD")
    @GenericGenerator(
            name = "SEQ_GEN_SOLICITUD",
            strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                @Parameter(name = "sequence_name", value = "MCLS_SOLICITUD"),
                @Parameter(name = "initial_value", value = "1"),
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
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecVigenciaFolio;

    @JoinColumn(name = "CVE_CURP", referencedColumnName = "CVE_CURP")
    @ManyToOne
    @Getter
    @Setter
    private McltPersona persona;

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
    @Column(name = "REF_TRABAJADOR")
    @Getter
    @Setter
    private String refTrabajador;
    @Column(name = "CVE_ENTIDAD_FEDERATIVA")
    @Getter
    @Setter
    private Long cveEntidadFederativa;
    @Column(name = "MOTIVO_BAJA_SOLICITUD")
    @Getter
    @Setter
    private String motivoBajaSolicitud;

    @JoinColumn(name = "CVE_ESTADO_SOLICITUD", referencedColumnName = "CVE_ESTADO_SOLICITUD")
    @Getter
    @Setter
    @ManyToOne(optional = false)
    private MclcEstadoSolicitud cveEstadoSolicitud;

    @JoinColumn(name = "CVE_ORIGEN_SOLICITUD", referencedColumnName = "CVE_ORIGEN_SOLICITUD")
    @Getter
    @Setter
    @ManyToOne(optional = false)
    private MclcOrigenSolicitud cveOrigenSolicitud;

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

    @JoinColumn(name = "CVE_ENTIDAD_FINANCIERA", referencedColumnName = "CVE_ENTIDAD_FINANCIERA")
    @Getter
    @Setter
    @ManyToOne(optional = false)
    private MclcEntidadFinanciera entidadFinanciera;

    @Column(name = "CVE_PROMOTOR")
    @Getter
    @Setter
    private Long cvePromotor;

    @Column(name = "CVE_ENTIDAD_FIN_MEJOR_OFERTA")
    @Getter
    @Setter
    private String cveEntidadFinMejorOferta;

//    @JsonManagedReference
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cveSolicitud", fetch = FetchType.EAGER)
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
        if (!(object instanceof McltSolicitud_2)) {
            return false;
        }
        McltSolicitud_2 other = (McltSolicitud_2) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }
}
