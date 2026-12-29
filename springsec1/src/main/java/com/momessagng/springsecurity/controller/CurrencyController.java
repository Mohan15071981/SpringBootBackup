package com.momessagng.springsecurity.controller;

import com.momessagng.springsecurity.CurrencyServiceConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2")
public class CurrencyController {
    @Autowired
    private CurrencyServiceConfiguration currencyServiceConfiguration;
    @RequestMapping("/currency-controller")
    CurrencyServiceConfiguration RetrieveCurrency(){
    return currencyServiceConfiguration ;
}


}
