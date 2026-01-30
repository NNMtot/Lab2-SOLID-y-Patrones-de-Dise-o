package com.espe.paymaster;

import com.espe.paymaster.repository.CloudPaymentRepository;
import com.espe.paymaster.service.PaymentService;

public class Main {

    public static void main(String[] args) {

        PaymentService service =
                new PaymentService(new CloudPaymentRepository());

        service.checkout(50.0, "EFECTIVO");
        service.checkout(120.5, "TARJETA");
    }
}
