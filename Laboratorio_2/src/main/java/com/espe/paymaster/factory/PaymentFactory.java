package com.espe.paymaster.factory;
import com.espe.paymaster.pyment.*;
public class PaymentFactory {

    public static MetodoPago createPayment(String type) {

        switch (type.toUpperCase()) {
            case "EFECTIVO":
                return new PagoEfectivo();
            case "TARJETA":
                return new PagoTarjeta();
            default:
                throw new IllegalArgumentException("Tipo de pago no valido");
        }
    }
}
