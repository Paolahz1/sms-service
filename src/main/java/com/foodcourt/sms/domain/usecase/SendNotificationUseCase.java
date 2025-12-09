package com.foodcourt.sms.domain.usecase;

import com.foodcourt.sms.domain.port.api.ISendNotificationServicePort;
import com.foodcourt.sms.domain.port.api.ISendPinServicePort;
import com.foodcourt.sms.domain.port.spi.ISmsPersistencePort;

public class SendNotificationUseCase implements ISendNotificationServicePort {

    private final ISmsPersistencePort persistencePort;

    public SendNotificationUseCase(ISmsPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }


    @Override
    public void sendNotification(String phone) {
        persistencePort.sendNotification(phone);
    }
}
