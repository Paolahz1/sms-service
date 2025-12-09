package com.foodcourt.sms.domain.port.api;

public interface ISendPinServicePort {
    void sendPin(String phone, String pin);
}
