/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.service;

import javax.ws.rs.ext.Provider;
import mx.gob.imss.dpes.calculocat.model.CatRequest;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
import mx.gob.imss.dpes.common.model.Notice;
import mx.gob.imss.dpes.common.rule.CatRule;
import mx.gob.imss.dpes.common.service.ServiceDefinition;
/**
 *
 * @author Diego Velazquez
 */
@Provider
public class CalcularCatService extends ServiceDefinition<CatRequest, CatRequest> {

    @Override
    public Message<CatRequest> execute(Message<CatRequest> request) 
            throws BusinessException {
        
        CatRequest cat = new CatRequest();
        CatRule rule = new CatRule ();
       cat.setCat(
             rule.apply(
             rule.new Input(
         request.getPayload().getMonto(),
         request.getPayload().getPlazo(),
         request.getPayload().getDescuentoMensual())).getCat());  
        cat.setCat(cat.getCat()*100);

        request.getHeader().addNotice( new Notice("HOLA MUNDO") );
        
        return request;
       
    }      
}
