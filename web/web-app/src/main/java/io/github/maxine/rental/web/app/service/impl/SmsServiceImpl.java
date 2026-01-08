package io.github.maxine.rental.web.app.service.impl;

import io.github.maxine.rental.web.app.service.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Mock SMS Service Implementation
 * <p>
 * This is a mock implementation that logs SMS sending requests instead of actually sending SMS.
 * It is used to replace the Aliyun SMS service implementation for open-source distribution.
 * </p>
 */
@Slf4j
@Service
public class SmsServiceImpl implements SmsService {

    @Override
    public void sendSms(String phone, String code) {
        log.info("Mock SMS Service: Would send verification code {} to phone number {}", code, phone);
        // Mock implementation: only log, do not call any third-party service
    }
}
