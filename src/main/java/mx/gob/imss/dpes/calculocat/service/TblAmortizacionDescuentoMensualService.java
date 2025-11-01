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
import mx.gob.imss.dpes.common.service.BaseService;
import mx.gob.imss.dpes.interfaces.prestamo.model.AmortizacionPorDescuento;
import mx.gob.imss.dpes.support.util.NumUtils;


/**
 *
 * @author gabriel.rios
 */
@Provider
public class TblAmortizacionDescuentoMensualService extends BaseService{
    
    static int PREC = 20;
    static int FINAL_PREC = 2;
    

    //BigDecimal Descuento_Solicitado;
    float Descuento_Solicitado;
    int Plazo;
    int nPlazo;
    float Cat;
    int nTemporalidad;
    double nInteres;
    double nIva;
    //BigDecimal nDenominador;
    double nDenominador;
    double nMonto;
    float nCat;
    double nPlazoMonto2;
    double nDescuento;
    double nInteresIva;
    double PagoInteres;
    double PagoInteresIva;
    double PagoCapital;
    double nMonto_A_Prestar;
    double CatSinIva;
    double IntersSinIva;
    double InteresConIva;
    double Comision;

    public static void main(String[] args) {
        TblAmortizacionDescuentoMensualService tblAmortizacion = new TblAmortizacionDescuentoMensualService();
        float descuentoMensual = 6684;
        float cat = 34;
        int plazo = 60;
        double monto=3000;
        tblAmortizacion.setInitVars(descuentoMensual,cat,plazo,monto);
        tblAmortizacion.getRows();
    }
    
    public List<AmortizacionPorDescuento> getAmortizacionList(float descuentoMensual,float cat,int plazo, double montoSolicitado){
        setInitVars(descuentoMensual,cat,plazo,montoSolicitado);
        return getRows();
    }

    public void setInitVars(float descuentoMensual,float catConIva,int plazo, double montoSolicitado) {
        nTemporalidad = 12;
        
        //Descuento_Solicitado = toBigDecimal(2724d);
        Descuento_Solicitado = descuentoMensual;
        
        Plazo = plazo;
        
        Comision = 0.00;
        
        CatSinIva = 28.752695;
        
        //nDenominador = toBigDecimal(0d);
        nDenominador = 0d;
        
        nDescuento = 0;
        
        IntersSinIva = Math.pow((1 + (CatSinIva / 100)), (1d / nTemporalidad)) - 1;
                 
        InteresConIva = IntersSinIva * 1.16;
        
        Cat = Double.valueOf((Math.pow((1 + (InteresConIva)), (nTemporalidad)) - 1) * 100).floatValue();
        log.log(Level.INFO,">>>TblAmortizacionDescuentoMensualService  Cat="+Cat+"  InteresConIva="+InteresConIva+" IntersSinIva="+IntersSinIva);
        InteresConIva =  Math.pow(((catConIva/100)+1), (1d/nTemporalidad)) - 1;
        IntersSinIva = InteresConIva/1.16;
        Cat=catConIva;
        log.log(Level.INFO,">>>TblAmortizacionDescuentoMensualService CALCULATED Cat="+Cat+"  InteresConIva="+InteresConIva+" IntersSinIva="+IntersSinIva);
        for (double nPlazoMonto = 1; nPlazoMonto <= Plazo; nPlazoMonto++) {
            nPlazoMonto2 = nPlazoMonto * -1;
            nDenominador = nDenominador + (Descuento_Solicitado) * Math.pow((1 + (Cat / 100)), (nPlazoMonto2 / nTemporalidad));
            
            //BigDecimal exp = BigDecimal.valueOf(nPlazoMonto2).divide(BigDecimal.valueOf(nTemporalidad),PREC,RoundingMode.HALF_UP);
            //BigDecimal base = BigDecimal.valueOf(1).add(toBigDecimal(Cat).divide(BigDecimal.valueOf(100),PREC,RoundingMode.HALF_UP));
            //nDenominador = nDenominador.add(Descuento_Solicitado.multiply(BigDecimalMath.pow(base, exp ) )  );
            //BigDecimal pow = BigDecimalMath.pow(base, exp).setScale(PREC,RoundingMode.HALF_UP);
            //log.log(Level.INFO,"BASE(1 + (Cat / 100)) ="+base);
            //log.log(Level.INFO,"EXP((nPlazoMonto2) / nTemporalidad) ="+exp);
            //log.log(Level.INFO,"pow="+pow);
            //log.log(Level.INFO,"nDenominador="+nDenominador+"  nPlazoMonto2="+nPlazoMonto2);
            //log.log(Level.INFO,"");
        
        }
        
        log.log(Level.INFO,"nDenominador="+nDenominador+"  Comision="+Comision);
        log.log(Level.INFO,"round(nDenominador, 2)="+(NumUtils.round(nDenominador, 2))+" (1 - Comision)="+(1 - Comision));
        
        nMonto_A_Prestar = NumUtils.round(nDenominador, 2) / (1 - Comision);

        Comision = Comision * nMonto_A_Prestar;

        nMonto= nMonto_A_Prestar - Comision;

        log.log(Level.INFO,"Descuento Solicitado:|"+Descuento_Solicitado);

        log.log(Level.INFO,"Plazo:|"+Plazo);

        log.log(Level.INFO,"Comision:|"+Comision);

        log.log(Level.INFO,"Cat Sin IVA:|"+CatSinIva + "%");

        log.log(Level.INFO,"Cat Con IVA:|"+Cat + "%");

        log.log(Level.INFO,"Monto a Prestar:|"+nMonto_A_Prestar);

        log.log(Level.INFO,"Interes mensual Con IVA:|"+NumUtils.round(InteresConIva * 100, 2) + "%");

        log.log(Level.INFO,"Interes mensual Sin IVA:|"+NumUtils.round((InteresConIva * 100) / 1.16, 2) + "%");

        log.log(Level.INFO,"Periodo|Saldo|Capital|Intereses|IVA|Descuento");

        log.log(Level.INFO,0 + "|" + nMonto + "|" + 0.00 + "|" + 0.00 + "|" + 0.00 + "|" + 0.00);
    }
    
    public List<AmortizacionPorDescuento> getRows(){
        List<AmortizacionPorDescuento> rowList = new LinkedList();
        for (double nPlazo = 1; nPlazo <= Plazo; nPlazo++) {

            PagoInteres = nMonto * IntersSinIva;

            PagoInteresIva = PagoInteres*0.16;

            PagoCapital = Descuento_Solicitado-PagoInteres-PagoInteresIva;

            nMonto = nMonto - PagoCapital;

            if(nPlazo == Plazo) {

                PagoCapital = PagoCapital + nMonto;

                PagoInteres = PagoInteres - nMonto;

                nMonto = 0;

            }
            

            log.log(Level.INFO,(int)nPlazo+"|"+nMonto+"|"+PagoCapital+"|"+PagoInteres+"|"+PagoInteresIva+"|"+Descuento_Solicitado);
            AmortizacionPorDescuento amortizacionRow = new AmortizacionPorDescuento();
            amortizacionRow.setPeriodo((int)nPlazo);
            amortizacionRow.setSaldo(NumUtils.round(nMonto,FINAL_PREC));
            amortizacionRow.setCapital(NumUtils.round(PagoCapital,FINAL_PREC));
            amortizacionRow.setIntereses(NumUtils.round(PagoInteres,FINAL_PREC));
            amortizacionRow.setIva(NumUtils.round(PagoInteresIva,FINAL_PREC));
            amortizacionRow.setDescuento((double)NumUtils.round(Descuento_Solicitado,FINAL_PREC));
            rowList.add(amortizacionRow);
        }
        return rowList;
    }
    
    

}
