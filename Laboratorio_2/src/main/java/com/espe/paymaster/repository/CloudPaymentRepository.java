package com.espe.paymaster.repository;

import com.espe.paymaster.singleton.TransactionLogger;

public class CloudPaymentRepository implements IPaymentRepository{
    @Override
    public void saveTransaction(String details) {
        TransactionLogger.getInstance().log("guarfdando en la nube:"+ details);

    }

}
