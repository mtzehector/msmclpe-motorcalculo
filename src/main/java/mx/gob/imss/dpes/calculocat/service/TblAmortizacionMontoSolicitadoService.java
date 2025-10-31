/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.gob.imss.dpes.calculocat.service;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import javax.ws.rs.ext.Provider;
//import static jdk.nashorn.internal.objects.NativeMath.round;
import static mx.gob.imss.dpes.calculocat.service.TblAmortizacionDescuentoMensualService.FINAL_PREC;
import mx.gob.imss.dpes.common.service.BaseService;
import mx.gob.imss.dpes.interfaces.prestamo.model.AmortizacionPorDescuento;
import mx.gob.imss.dpes.support.util.NumUtils;

/**
 *
 * @author gabriel.rios
 */
@Provider
public class TblAmortizacionMontoSolicitadoService extends BaseService{
    
 float Monto_Prestamo;

 int Plazo;

 int nPlazo;

 double Cat;

 int nTemporalidad;

 double nInteres;

 double nDenominador;

 double nMonto;

 double nPlazoMonto2;

 double nDescuento;

 double nInteresIva;

 double PagoInteres;

 double PagoInteresIva;

 double PagoCapital;

 double CatSinIva;

 double IntersSinIva;

 double InteresConIva;

 double Comision;

    public static void main(String[] args) {
        TblAmortizacionMontoSolicitadoService tblAmortizacion = new TblAmortizacionMontoSolicitadoService();
        int montoSolicitado = 84795;
        float cat = 34;
        int plazo = 60;
        float descuentoMensual = 0.0f;
        tblAmortizacion.setInitVars(montoSolicitado,cat,plazo,descuentoMensual);
        tblAmortizacion.getRows();
    }
    
    public List<AmortizacionPorDescuento> getAmortizacionList(float montoSolicitado,float cat,int plazo,float descuentoMensual){
        setInitVars(montoSolicitado,cat,plazo,descuentoMensual);
        return getRows();
    }

    public void setInitVars(float montoSolicitado,float catConIva,int plazo,float descuentoMensual) {
         nTemporalidad = 12;

        Monto_Prestamo = montoSolicitado;

        Plazo = plazo;

        CatSinIva = 28.752695;

        nMonto = Monto_Prestamo;

        Comision = 0.00;

        nDenominador = 0;

        nDescuento = 0;
        
        IntersSinIva = Math.pow((1 + (CatSinIva / 100)), (1d / nTemporalidad)) - 1;

        InteresConIva = IntersSinIva * 1.16;

        Cat = NumUtils.round((Math.pow((1+(InteresConIva)),(nTemporalidad))-1)*100,2);
        
        log.log(Level.INFO,">>>TblAmortizacionMontoSolicitadoService  Cat="+Cat+"  InteresConIva="+InteresConIva+" IntersSinIva="+IntersSinIva);
        InteresConIva =  Math.pow(((catConIva/100)+1), (1d/nTemporalidad)) - 1;
        IntersSinIva = InteresConIva/1.16;
        Cat=catConIva;
        log.log(Level.INFO,">>>TblAmortizacionMontoSolicitadoService CALCULATED Cat="+Cat+"  InteresConIva="+InteresConIva+" IntersSinIva="+IntersSinIva);
        
        //For nPlazoMonto In 1..Plazo Loop
        for (double nPlazoMonto = 1; nPlazoMonto <= Plazo; nPlazoMonto++) {

            nPlazoMonto2 = nPlazoMonto * -1;

            nDenominador = nDenominador + Math.pow((1+(Cat/100)),((nPlazoMonto2)/nTemporalidad));

        }
        
        nDescuento = (nMonto-Comision) / nDenominador;

        nMonto = nMonto-Comision;

        log.log(Level.INFO,"Monto Solicitado:|"+Monto_Prestamo);

        log.log(Level.INFO,"Plazo:|"+Plazo);

        log.log(Level.INFO,"Comision:|"+Comision);

        log.log(Level.INFO,"Cat Sin IVA:|"+CatSinIva+"%");

        log.log(Level.INFO,"Cat Con IVA:|"+Cat+"%");

        log.log(Level.INFO,"Descuento Mensual:|"+nDescuento);

        //log.log(Level.INFO,"Interes mensual Con IVA:|"+round(InteresConIva*100,2)+"%");

        //log.log(Level.INFO,"Interes mensual Sin IVA:|"+round(IntersSinIva*100,2)+"%");

        log.log(Level.INFO,"Periodo|Saldo|Capital|Intereses|IVA|Descuento");

        log.log(Level.INFO,0+"|"+nMonto+"|"+0.00+"|"+0.00+"|"+0.00+"|"+0.00);
    }
    
    protected List<AmortizacionPorDescuento> getRows(){
        
         List<AmortizacionPorDescuento> rowList = new LinkedList();
         for (double nPlazo = 1; nPlazo <= Plazo; nPlazo++) {

            PagoInteres = nMonto * IntersSinIva;

            PagoInteresIva = PagoInteres*0.16;

            PagoCapital = nDescuento-PagoInteres-PagoInteresIva;

            nMonto = nMonto - PagoCapital;

            if(nPlazo == Plazo){

                PagoCapital = PagoCapital + nMonto;

                PagoInteres = PagoInteres - nMonto;

                nMonto = 0;

            }

            log.log(Level.INFO,(int)nPlazo+"|"+nMonto+"|"+PagoCapital+"|"+PagoInteres+"|"+PagoInteresIva+"|"+nDescuento);
            AmortizacionPorDescuento amortizacionRow = new AmortizacionPorDescuento();
            amortizacionRow.setPeriodo((int)nPlazo);
            amortizacionRow.setSaldo(NumUtils.round(nMonto,FINAL_PREC));
            amortizacionRow.setCapital(NumUtils.round(PagoCapital,FINAL_PREC));
            amortizacionRow.setIntereses(NumUtils.round(PagoInteres,FINAL_PREC));
            amortizacionRow.setIva(NumUtils.round(PagoInteresIva,FINAL_PREC));
            amortizacionRow.setDescuento((double)NumUtils.round(nDescuento,FINAL_PREC));
            rowList.add(amortizacionRow);
        }
        return rowList;

        
    }
    
    
    
    
    
    
    
    

}
