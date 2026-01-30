package com.espe.paymaster.pyment;

public class PagoTarjeta implements MetodoPago{
    @Override
    public void realizarPago(double amount){
        System.out.println(" Pago en Tarjeta "+amount);
    }

}
