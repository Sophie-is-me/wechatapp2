package com.ansidale.webapp.service;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.Map;

public interface WxPayService  {

    Map<String, String> jsapiPay(String openid, String outTradeNo, Integer totalFee, String description);

}
