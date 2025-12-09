package com.foodcourt.sms.application.handler;

import com.foodcourt.sms.application.dto.SendNotificationCommand;
import com.foodcourt.sms.application.dto.SendPinCommand;

public interface ISmsHandler {

    void sendPin(SendPinCommand command);
    void sendNotification(SendNotificationCommand command);
}
