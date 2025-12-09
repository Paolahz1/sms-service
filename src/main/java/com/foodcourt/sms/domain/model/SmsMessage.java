package com.foodcourt.sms.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SmsMessage {

    private String phoneNumber;
    private String ping;
}
