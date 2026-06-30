package com.spring.SpringBootApp.design_patterns.adapter_dp;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
public class LegacyPaymentProcessor {

    public int processLegacyPayment(String customerId, BigDecimal paymentAmount,
                                    String paymentCurrency,String beneficiaryAcntNo){
        try{
            System.out.println("Internal logic to process payment");

        }catch (Exception e){
            return 0 ;

        }
        return 1;
    }

}
