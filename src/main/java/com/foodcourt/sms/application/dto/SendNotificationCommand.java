package com.foodcourt.sms.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SendNotificationCommand {

    private String phoneNumber;

}
