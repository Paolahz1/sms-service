package com.foodcourt.sms.domain.port.spi;

public interface ISmsPersistencePort {
    void sendPin(String phone, String pin);
    void sendNotification(String phone);
}
