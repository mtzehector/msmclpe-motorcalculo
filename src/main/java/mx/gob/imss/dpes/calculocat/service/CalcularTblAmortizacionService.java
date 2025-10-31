/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.service;

//import java.util.LinkedList;
import java.util.List;
import javax.inject.Inject;
import javax.ws.rs.ext.Provider;
//import static jdk.nashorn.internal.objects.NativeMath.round;
//import mx.gob.imss.dpes.calculocat.model.CatRequest;
//import static mx.gob.imss.dpes.calculocat.service.TblAmortizacionDescuentoMensualService.FINAL_PREC;
import mx.gob.imss.dpes.common.enums.TipoSimulacionEnum;
import mx.gob.imss.dpes.common.exception.BusinessException;
import mx.gob.imss.dpes.common.model.Message;
//import mx.gob.imss.dpes.common.model.Notice;
//import mx.gob.imss.dpes.common.rule.CatRule;
import mx.gob.imss.dpes.common.service.ServiceDefinition;
import mx.gob.imss.dpes.interfaces.prestamo.model.AmortizacionInsumos;
import mx.gob.imss.dpes.interfaces.prestamo.model.AmortizacionPorDescuento;
import mx.gob.imss.dpes.support.util.NumUtils;
/**
 *
 * @author gabriel.rios
 */
@Provider
public class CalcularTblAmortizacionService extends ServiceDefinition<AmortizacionInsumos, AmortizacionInsumos> {
    @Inject
    TblAmortizacionDescuentoMensualService tblAmortizacionDescuentoService;
    
    @Inject
    TblAmortizacionMontoSolicitadoService tblAmortizacionMontoService;
    @Override
    public Message<AmortizacionInsumos> execute(Message<AmortizacionInsumos> request) 
            throws BusinessException {
        
         
        return request;
       
    }  

    public List<AmortizacionPorDescuento> getAmortizacionList(AmortizacionInsumos insumos){
        if(insumos.getCveTipoSimulacion().compareTo(TipoSimulacionEnum.MONTO.toValue())==0){
            return tblAmortizacionMontoService.getAmortizacionList(insumos.getImporteMontoSolicitado().floatValue(),insumos.getCat().floatValue(),insumos.getPlazo(),insumos.getImporteDescuentoMensual().floatValue());
        }
        else{
            return tblAmortizacionDescuentoService.getAmortizacionList(insumos.getImporteDescuentoMensual().floatValue(),insumos.getCat().floatValue(),insumos.getPlazo(),insumos.getImporteMontoSolicitado());
        }
    }
    
    public List<AmortizacionPorDescuento> getAmortizacionList(int cvesolicitud){
        int montoSolicitado = 84795;
        float cat = 34;
        int plazo = 60;
        float descuentoMensual = 100f;
        return tblAmortizacionMontoService.getAmortizacionList(montoSolicitado,cat,plazo,descuentoMensual);
    }
    
    
    
}
