package com.spring.SpringBootApp.design_patterns.adapter_dp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProcessPaymentAdapter implements ProcessPayment{

    @Autowired
    private  LegacyPaymentProcessor legacyPaymentProcessor;


    @Override
    public PaymentResponse doPayment(PaymentRequest paymentRequest) {


        try {
            int responseid = legacyPaymentProcessor.processLegacyPayment(
                    paymentRequest.getCustomerId(),
                    paymentRequest.getPaymentAmount(),
                    paymentRequest.getPaymentCurrency(),
                    paymentRequest.getBeneficiaryAcntNo()
            );
            if(responseid==1){
                PaymentResponse paymentResponse = PaymentResponse.builder()
                        .responseId("AAA01")
                        .responseStatus("Payment Made Fine")
                        .build();
                return paymentResponse;
           }

        }catch (Exception e){
            log.info("Exception",e);
        }
        return null;
    }
}
