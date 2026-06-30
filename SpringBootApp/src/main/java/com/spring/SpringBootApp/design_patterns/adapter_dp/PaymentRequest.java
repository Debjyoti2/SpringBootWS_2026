package com.spring.SpringBootApp.design_patterns.adapter_dp;


import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    private String customerId;
    private BigDecimal paymentAmount;
    private String paymentCurrency;
    private String beneficiaryAcntNo;


}
