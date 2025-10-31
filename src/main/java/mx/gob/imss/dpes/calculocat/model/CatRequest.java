/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.model;

import lombok.Getter;
import lombok.Setter;
import mx.gob.imss.dpes.common.model.BaseModel;

/**
 *
 * @author Diego Velazquez
 */
public class CatRequest extends BaseModel{
    
    @Getter @Setter private Double monto;
    @Getter @Setter private Integer plazo;
    @Getter @Setter private Double descuentoMensual;
    @Getter @Setter private Double cat;
    
}
