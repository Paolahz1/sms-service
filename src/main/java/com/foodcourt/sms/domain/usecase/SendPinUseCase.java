package com.foodcourt.sms.domain.usecase;

import com.foodcourt.sms.domain.port.api.ISendPinServicePort;
import com.foodcourt.sms.domain.port.spi.ISmsPersistencePort;

public class SendPinUseCase implements ISendPinServicePort {

    private final ISmsPersistencePort persistencePort;

    public SendPinUseCase(ISmsPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    public void sendPin(String phone, String pin) {
        persistencePort.sendPin(phone, pin);
    }

}
