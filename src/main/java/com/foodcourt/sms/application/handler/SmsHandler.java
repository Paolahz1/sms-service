package com.foodcourt.sms.application.handler;

import com.foodcourt.sms.application.dto.SendNotificationCommand;
import com.foodcourt.sms.application.dto.SendPinCommand;
import com.foodcourt.sms.domain.port.api.ISendNotificationServicePort;
import com.foodcourt.sms.domain.port.api.ISendPinServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class SmsHandler implements ISmsHandler{

    private final ISendPinServicePort sendPinServicePort;
    private final ISendNotificationServicePort sendNotificationServicePort;

    @Override
    public void sendPin(SendPinCommand command) {
        sendPinServicePort.sendPin(command.getPhoneNumber(), command.getPin());
    }

    @Override
    public void sendNotification(SendNotificationCommand command) {
        sendNotificationServicePort.sendNotification(command.getPhoneNumber());
    }

}
