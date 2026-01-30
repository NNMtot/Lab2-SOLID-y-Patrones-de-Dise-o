package com.espe.paymaster.pyment;

public class PagoEfectivo implements MetodoPago {
    @Override
    public void realizarPago(double amount) {
        System.out.println(" Pago en efectivo "+amount);
    }
}
