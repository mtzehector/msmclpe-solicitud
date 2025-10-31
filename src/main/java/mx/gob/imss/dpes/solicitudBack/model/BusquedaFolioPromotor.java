/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.solicitudBack.model;

import lombok.Data;
import mx.gob.imss.dpes.common.model.BaseModel;

/**
 *
 * @author edgar.arenas
 */
@Data
public class BusquedaFolioPromotor extends BaseModel{
    
    private String numFolio;
    private Long cveEntidadFinanciera;
    private Long cvePromotor;
}
