package com.foodcourt.sms.infrastructure.configuration;

import com.foodcourt.sms.domain.port.api.ISendNotificationServicePort;
import com.foodcourt.sms.domain.port.api.ISendPinServicePort;
import com.foodcourt.sms.domain.port.spi.ISmsPersistencePort;
import com.foodcourt.sms.domain.usecase.SendNotificationUseCase;
import com.foodcourt.sms.domain.usecase.SendPinUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SmsConfiguration {

    private final ISmsPersistencePort persistencePort;

    @Bean
    public ISendPinServicePort sendPinServicePort(){
        return new SendPinUseCase(persistencePort);
    }

    @Bean
    public ISendNotificationServicePort sendNotificationServicePort(){
        return new SendNotificationUseCase(persistencePort);
    }
}
