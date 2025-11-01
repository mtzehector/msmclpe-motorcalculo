/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.service;

import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.calculocat.model.PagoMensualRequest;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.rule.PagoMensualRule;
import mx.gob.imss.dpes.common.service.ServiceDefinition;

/**
 *
 * @author Diego Velazquez
 */
@Provider
public class CalcularPagoMensualService
        extends ServiceDefinition<PagoMensualRequest, PagoMensualRequest> {

    @Override
    public Message<PagoMensualRequest> execute(Message<PagoMensualRequest> request)
            throws BusinessException {
        
        PagoMensualRequest descuento = new PagoMensualRequest();
        
        PagoMensualRule rule = new PagoMensualRule();
        
        descuento.setDescuentoMensual(
               rule.apply(
               rule.new Input(
               
               request.getPayload().getMonto(),
               request.getPayload().getPlazo(),
               request.getPayload().getCat()/100d)).getPagoMensual());
                         
        return new Message<>(descuento);
            
    }
    
}
