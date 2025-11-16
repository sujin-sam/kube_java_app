package com.sujin.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class Controller {

    @Autowired
    Service service;

    @GetMapping(value = "/process-trade")
    public ResponseEntity<CustomResponse> tradeJob(@RequestParam(name = "tradeDate") LocalDate tradeDate, @RequestParam(name = "symbol") String symbol, @RequestParam(name = "tradeCount") int tradeCount){

        CustomResponse customResponse = service.processTrades(tradeDate, symbol, tradeCount);

        if(customResponse.getStatus().contains("fail"))
            return new ResponseEntity<>(customResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        else
            return new ResponseEntity<>(customResponse, HttpStatus.OK);

    }

}
