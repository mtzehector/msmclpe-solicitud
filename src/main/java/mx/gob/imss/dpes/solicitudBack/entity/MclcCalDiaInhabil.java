package mx.gob.imss.dpes.solicitudBack.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;
import mx.gob.imss.dpes.common.entity.LogicDeletedEntity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Date;
import mx.gob.imss.dpes.support.config.CustomDateDeserializer;
import mx.gob.imss.dpes.support.config.CustomDateSerializer;

@Entity
@Table(name = "MCLC_CAL_DIA_INHABIL")
@Data
public class MclcCalDiaInhabil extends LogicDeletedEntity<Long> {

  private static final long serialVersionUID = 1L;

  @Id
  @Basic(optional = false)
  @NotNull
  @Column(name = "CVE_CAL_DIA_INHABIL")
  private Long id;
  @Column(name = "FEC_DIA_INHABIL")
  @JsonDeserialize( using = CustomDateDeserializer.class )
  @JsonSerialize(using = CustomDateSerializer.class)
  private Date diaInhabil;
  
   @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof MclcCalDiaInhabil)) return false;
    MclcCalDiaInhabil that = (MclcCalDiaInhabil) o;
    return id.equals(that.id);
  }
}
