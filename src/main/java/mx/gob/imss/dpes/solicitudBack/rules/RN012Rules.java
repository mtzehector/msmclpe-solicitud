/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.rules;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Random;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.rule.BaseRule;
import mx.gob.imss.dpes.interfaces.solicitud.model.Solicitud;
import mx.gob.imss.dpes.solicitudBack.entity.McltSolicitud;

/**
 *
 * @author eduardo.loyo
 */
public class RN012Rules extends BaseRule<RN012Rules.Input, RN012Rules.Output> {

    @Override
    public Output apply(Input input) {
        int number = Integer.parseInt(input.solicitud.getConsecutivo());        
        String consecutivo = String.format("%05d", number);  // 000009 
        System.out.println("El consecutivo: "+consecutivo);
        final String[] folio = new String[4];
        DateFormat formatoAnio = new SimpleDateFormat("yy");
        DateFormat formatoMes = new SimpleDateFormat("MM");
        String anio = formatoAnio.format(input.solicitud.getAltaRegistro());
        String mes = formatoMes.format(input.solicitud.getAltaRegistro());
        folio[0] = mes;
        folio[1] = anio;
        folio[2] = input.solicitud.getDelegacion();
        folio[3] = consecutivo;
        String folioFormado = this.armarFolio(folio);
        return new Output(folioFormado);
    }

    /**
     *
     * @param cadenaFolio [0] MM = mes [1] AA = año [2] DD = delegación [3]
     * CCCCCC = consecutivo [4] -D = número aleatorio
     * @return String folio
     */
    private String armarFolio(String[] cadenaFolio) {
        final int MINIMUM = 1;
        final int MAX = 9;
        Random random = new Random();
        Integer v = random.nextInt(MAX - MINIMUM) + MINIMUM;
        //QUITAR ERPE
       // String folio = cadenaFolio[0] + cadenaFolio[1] + cadenaFolio[2] + "03" + "-" + v.toString();
      String folio = cadenaFolio[0] + cadenaFolio[1] + cadenaFolio[2] + cadenaFolio[3]+ "-" + v.toString();
        System.out.println("folio: " + folio + " Tamaño: " + folio.length());
        return folio;
    }

    public class Input extends BaseModel {

        private Solicitud solicitud;

        public Input(Solicitud solicitud) {
            this.solicitud = solicitud;
        }
    }

    public class Output extends BaseModel {

        private String folio;

        public Output(String folio) {
            this.folio = folio;
        }
        public String getSolicitud(){
            return this.folio;
        }
    }

}
