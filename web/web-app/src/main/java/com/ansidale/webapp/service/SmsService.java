package com.ansidale.webapp.service;

public interface SmsService {
    boolean send(String phone, String code);
}
