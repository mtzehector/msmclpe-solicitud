/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.model;

import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.interfaces.pensionado.model.Pensionado;

/**
 *
 * @author eduardo.loyo
 */
public class SolicitudRequestModel extends BaseModel {

    @Getter
    @Setter
    private String nss;
    @Getter
    @Setter
    private String grupoFamiliar;
    @Getter
    @Setter
    private Long[] estados;
   
}
