/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.endpoint;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.calculocat.model.CatRequest;
import mx.gob.imss.dpes.calculocat.model.PagoMensualRequest;
import mx.gob.imss.dpes.calculocat.service.CalcularCatService;
import mx.gob.imss.dpes.calculocat.service.CalcularPagoMensualService;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;

import mx.gob.imss.dpes.common.service.ServiceDefinition;
import org.eclipse.microprofile.openapi.annotations.Operation;

/**
 *
 * @auor Diego Velazquez
 */
@Path("/cat")
@RequestScoped
public class CalculoCatEndPoint extends BaseGUIEndPoint<CatRequest, BaseModel, BaseModel> {
    
    @Inject
    CalcularCatService catService;
    
    @Inject
    CalcularPagoMensualService pagoMensualService;
    
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Obtiene el cat del prestamo",
            description = "Obtiene el cat del prestamo")
    public Response getCat(CatRequest request) throws BusinessException {

        ServiceDefinition[] steps = {catService};
        
        Message<CatRequest> response = catService.executeSteps(steps, new Message<>(request));
        
        return toResponse(response);
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/descuentoMensual")
    public Response getDescuentoMensual(PagoMensualRequest request) throws BusinessException{
       
       ServiceDefinition[] steps = {pagoMensualService};
       
       Message<PagoMensualRequest> response = pagoMensualService.executeSteps(steps, new Message<>(request));
      
       return toResponse(response);
       
   }
    
    
}