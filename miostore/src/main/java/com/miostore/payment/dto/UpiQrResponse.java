package com.miostore.payment.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class UpiQrResponse {
    private String qrDataUrl;
    private String upiLink;

}
