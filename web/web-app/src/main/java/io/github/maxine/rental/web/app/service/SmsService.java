package io.github.maxine.rental.web.app.service;

public interface SmsService {

    void sendSms(String phone, String code);
}
