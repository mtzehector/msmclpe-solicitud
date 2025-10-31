package mx.gob.imss.dpes.solicitudBack.rules;

import java.util.Calendar;
import java.util.Date;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.rule.BaseRule;



public class RN013Rules extends BaseRule<RN013Rules.Input, RN013Rules.Output> {

  @Override
  public RN013Rules.Output apply(Input input) {

    Date fecInicio = input.fecInicio;
    Date limNomina = input.corteNomina;
    Integer diasInhabiles = input.diasInhabiles != null ?  input.diasInhabiles : 5;
    
    Calendar cal = Calendar.getInstance();
    cal.setTime(fecInicio);
    
    // MONDAY es 2, FRIDAY es 6
    int dayWeek = cal.get(Calendar.DAY_OF_WEEK);
    cal.add(Calendar.DATE, sumaDias(dayWeek, diasInhabiles) );
    
    Date fecFin = cal.getTime();
    
    Calendar calLimiteNominaSup = Calendar.getInstance();
    calLimiteNominaSup.setTime(limNomina);    
    calLimiteNominaSup.add(Calendar.DATE, -3);
    
    Calendar calLimiteNominaInf = Calendar.getInstance();
    calLimiteNominaInf.setTime(limNomina);    
    calLimiteNominaInf.add(Calendar.DATE, 1);
    
    Calendar calInicio = Calendar.getInstance();
    calInicio.setTime(fecInicio);
    
    
    if( calInicio.getTime().getTime()  > calLimiteNominaSup.getTime().getTime()
      && calInicio.getTime().getTime() <  calLimiteNominaInf.getTime().getTime() ){    
      return new Output(fecInicio);    
    }
    
    if( fecFin.getTime()  > calLimiteNominaSup.getTime().getTime()
      && fecFin.getTime() <  calLimiteNominaInf.getTime().getTime() ){    
      return new Output( calLimiteNominaSup.getTime() );    
    }
    

    return new Output(fecFin);
  }

  /*
   * A partir del diaSemana, indicar cuantos
   * dias naturales se deben agregar a los dias habiles
   * es decir cuantos sabados y domingos ocurren entre diaSemana y 
   * diaSemana mas diasHabiles.
   * Refactor a esta funcion
   */
  public int sumaDias(int diaSemana, long diasHabiles) {
    int dias;
    
    double semanas = Math.ceil( diasHabiles/7d );
    dias = (int)( diasHabiles + (long)semanas*2);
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
    private Date fecFinVigencia;

    public Output(Date fecFinVigencia) {
      this.fecFinVigencia = fecFinVigencia;
    }

    public Date getFecFinVigencia() {
      return this.fecFinVigencia;
    }
  }
}
