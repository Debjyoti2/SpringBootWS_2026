package com.spring.SpringBootApp.design_patterns.adapter_dp;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {

    private String responseId;
    private String responseStatus;


}
