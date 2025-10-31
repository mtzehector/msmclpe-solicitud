package mx.gob.imss.dpes.solicitudBack.rules;

import java.util.Calendar;
import java.util.Date;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.rule.BaseRule;

public class RN098Rules extends BaseRule<RN098Rules.Input, RN098Rules.Output> {

  @Override
  public RN098Rules.Output apply(Input input) {

    Date corteNomina = input.corteNomina;
    Integer diasInhabiles = input.diasInhabiles != null ? input.diasInhabiles : 0;
    boolean primeraVez = diasInhabiles > 0 ? false : true;
    
    Calendar cal = Calendar.getInstance();
    cal.setTime(corteNomina  );
    cal.set( Calendar.DAY_OF_MONTH, cal.getMaximum( Calendar.DAY_OF_MONTH ) );
    
    Date ultimoDia = diasInhabiles > 0 ? input.fecInicio : cal.getTime();

    cal.setTime(ultimoDia);
    
    if (primeraVez && cal.get(Calendar.DAY_OF_WEEK) > Calendar.SUNDAY && cal.get(Calendar.DAY_OF_WEEK) < Calendar.SATURDAY ){
      return new Output(ultimoDia);
    }else if (primeraVez){
      int diasRestar = cal.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY ?  2 : 1;
      
      cal.add(Calendar.DATE, diasRestar*-1);
      
      return new Output( cal.getTime() );
    }

    cal.add(Calendar.DATE, restaDias( cal.get(Calendar.DAY_OF_WEEK) , diasInhabiles)*-1);

    Date descNomina = cal.getTime();

    return new Output(descNomina);
  }

  public int restaDias(int diaSemana, long diasInhabiles) {
    int dias;
    
    double semanas = Math.ceil( diasInhabiles/7d );
    dias = (int)( diasInhabiles - (long)semanas*2);
    return dias;    
  }

  public class Input extends BaseModel {
    private Date fecInicio;
    private Date corteNomina;
    private Integer diasInhabiles;

    public Input(Date fecInicioVigencia, Date corteNomina, Integer diasInhabiles) {
      this.fecInicio = fecInicioVigencia;
      this.corteNomina = corteNomina;
      this.diasInhabiles = diasInhabiles;
    }
  }

  public class Output extends BaseModel {
    private Date fecDescNomina;

    public Output(Date fecDescNomina) {
      this.fecDescNomina = fecDescNomina;
    }

    public Date getFecDescNomina() {
      return this.fecDescNomina;
    }
  }
}
