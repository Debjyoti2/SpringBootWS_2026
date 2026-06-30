package com.spring.SpringBootApp.design_patterns.adapter_dp;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@Tag(name = "PaymentController",description = "This is PaymentController")
public class PaymentController {

    @Autowired
   private ProcessPaymentAdapter paymentAdapter ;

    @PostMapping("/do-payment")
    public PaymentResponse doPayment(@RequestBody PaymentRequest paymentRequest){
        PaymentResponse paymentResponse =  paymentAdapter.doPayment(paymentRequest);
        return paymentResponse;
    }


}
