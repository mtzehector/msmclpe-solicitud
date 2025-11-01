/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import lombok.Data;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;
import mx.gob.imss.dpes.support.config.CustomDateDeserializer;
import mx.gob.imss.dpes.support.config.CustomDateSerializer;

/**
 *
 * @author salvador.pocteco
 */
@Entity
@Table(name = "MCLC_CALENDARIO_NOMINA")
@Data
public class MclcCalendarioNomina extends LogicDeletedEntity<Long> {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "CVE_CALENDARIO_NOMINA", nullable = false)
    private Long id;

    @Basic(optional = false)
    @NotNull
    @Column(name = "NUM_PERIODO_NOMINA", nullable = false)
    private int numPeriodoNomina;

    @Basic(optional = false)
    @NotNull
    @Column(name = "FEC_INICIO_CAPTURA", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecInicioCaptura;

    @Basic(optional = false)
    @NotNull
    @Column(name = "FEC_DESCUENTO")
    @Temporal(TemporalType.TIMESTAMP)
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecDescuento;

    @Basic(optional = false)
    @NotNull
    @Column(name = "FEC_FIN_CAPTURA", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecFinCaptura;

    @Basic(optional = false)
    @NotNull
    @Column(name = "FEC_INICIO_EJECUCION", nullable = false)
    @Temporal(TemporalType.DATE)
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecInicioEjecucion;

    @Basic(optional = false)
    @NotNull
    @Column(name = "FEC_FIN_EJECUCION", nullable = false)
    @Temporal(TemporalType.DATE)
    @JsonDeserialize(using = CustomDateDeserializer.class)
    @JsonSerialize(using = CustomDateSerializer.class)
    private Date fecFinEjecucion;

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MclcCalendarioNomina)) {
            return false;
        }
        MclcCalendarioNomina other = (MclcCalendarioNomina) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

}
