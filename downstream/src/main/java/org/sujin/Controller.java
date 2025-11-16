package org.sujin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class Controller {

    private static final Logger logger = LoggerFactory.getLogger(Controller.class);

    @Autowired
    Service service;

    @GetMapping(value = "/trade", produces = "application/json")
    public ResponseEntity<CustomResponse> getTrade(@RequestParam(name="tradeDate") LocalDate tradeDate, @RequestParam(name="symbol") String symbol, @RequestParam(name="limit") int limit){

        List<Trade> tradeList = service.tradeListService(tradeDate, symbol, limit);

        if(tradeList.isEmpty())
            return new ResponseEntity<>(new CustomResponse("success", null), HttpStatus.OK);

        return new ResponseEntity<>(new CustomResponse("success", tradeList), HttpStatus.OK);

    }

    @PostMapping(value = "/trade", consumes = "application/json", produces = "application/json")
    public ResponseEntity<CustomResponse> postTrade(@RequestBody Trade trade){

        int rowsInserted = service.processTradeService(trade);

        if(rowsInserted > 0)
            return new ResponseEntity<>(new CustomResponse("success", null), HttpStatus.OK);
        else
            return new ResponseEntity<>(new CustomResponse("fail", null), HttpStatus.INTERNAL_SERVER_ERROR);

    }

}
