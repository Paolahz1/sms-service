package com.foodcourt.sms.infrastructure.input.rest;

import com.foodcourt.sms.application.dto.SendNotificationCommand;
import com.foodcourt.sms.application.dto.SendPinCommand;
import com.foodcourt.sms.application.handler.ISmsHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sms-service")
@RequiredArgsConstructor

public class SmsController {

    private final ISmsHandler handler;

    @PostMapping("/pin")
    public ResponseEntity<Void> sendPin(@RequestBody SendPinCommand command) {
        handler.sendPin(command);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/notification")
    public ResponseEntity<Void> sendNotification(@RequestBody SendNotificationCommand command) {
        handler.sendNotification(command);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
