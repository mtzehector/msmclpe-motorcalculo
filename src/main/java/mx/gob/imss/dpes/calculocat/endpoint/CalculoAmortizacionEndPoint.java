/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.endpoint;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mx.gob.imss.dpes.calculocat.model.PagoMensualRequest;
import mx.gob.imss.dpes.calculocat.service.CalcularPagoMensualService;
import mx.gob.imss.dpes.calculocat.service.CalcularTblAmortizacionService;
import mx.gob.imss.dpes.common.endpoint.BaseGUIEndPoint;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.BaseModel;
import mx.gob.imss.dpes.common.model.Message;

import mx.gob.imss.dpes.common.service.ServiceDefinition;
import mx.gob.imss.dpes.interfaces.prestamo.model.AmortizacionInsumos;
import mx.gob.imss.dpes.interfaces.prestamo.model.AmortizacionPorDescuento;
import org.eclipse.microprofile.openapi.annotations.Operation;

/**
 *
 * @auor gabriel.rios
 */
@Path("/tblamortizacion")
@RequestScoped
public class CalculoAmortizacionEndPoint extends BaseGUIEndPoint<AmortizacionInsumos, BaseModel, BaseModel> {
    
    @Inject
    CalcularTblAmortizacionService tblAmortizacionService;
    
    @Inject
    CalcularPagoMensualService pagoMensualService;
    
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Obtiene tabla amortizacion del prestamo",
            description = "Obtiene tabla amortizacion del prestamo")
    public Response getAmortizacionTbl(AmortizacionInsumos request) throws BusinessException {
        log.log(Level.INFO,">>>>/tblamortizacion CalculoAmortizacionEndPoint request= {0}", request);
        List<AmortizacionPorDescuento> response = tblAmortizacionService.getAmortizacionList(request);
        
        return toResponse(new Message((Serializable)response));
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/cvesolicitud")
    public Response getAmortizacionTblCveSolicitud(AmortizacionInsumos request) throws BusinessException{
       
       
       log.log(Level.INFO,">>>>/tblamortizacion/cvesolicitud CalculoAmortizacionEndPoint cvesolicitud= {0}", request.getCveSolicitud());
        List<AmortizacionPorDescuento> response = tblAmortizacionService.getAmortizacionList(request.getCveSolicitud().intValue());
        
        return toResponse(new Message((Serializable)response));
       
   }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/capitalinsoluto")
    public Response getMontoInsoluto(AmortizacionInsumos request) throws BusinessException{
       
       
       log.log(Level.INFO,">>>>/tblamortizacion/capitalinsoluto CalculoAmortizacionEndPoint folioSipre= {0}", request.getFolioSipre());
       log.log(Level.INFO,">>>>/tblamortizacion/capitalinsoluto CalculoAmortizacionEndPoint numMensualidad= {0}", request.getNumMensualidad());
       float ret = 345345.46f; 
        return toResponse(new Message((ret)));
       
   }
    
    
}