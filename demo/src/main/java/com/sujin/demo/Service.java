package com.sujin.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@org.springframework.stereotype.Service
public class Service {

    private static final Logger logger = LoggerFactory.getLogger(Service.class);

    RestTemplate restTemplate = new RestTemplate();

    @Autowired
    TradeRepository tradeRepository;

    @Value("${downstream.trade.url}")
    private String url;

    public CustomResponse getTrades(LocalDate tradeDate, String symbol, int tradeCount){

        URI uri = UriComponentsBuilder.fromUriString(url)
                .queryParam("tradeDate", tradeDate)
                .queryParam("symbol", symbol)
                .queryParam("limit", tradeCount)
                .build()
                .toUri();

        return restTemplate.getForObject(uri, CustomResponse.class);

    }

    public CustomResponse processTrades(LocalDate tradeDate, String symbol, int tradeCount){

        CustomResponse tradeResponse = getTrades(tradeDate, symbol, tradeCount);

        if(tradeResponse.getStatus().equals("fail"))
            return new CustomResponse("get trades failed", null);
        else{

            List<Trade> tradeList = tradeResponse.getData();

            if(tradeList == null)
                return new CustomResponse("no trades found to process", null);

            for (Trade trade: tradeList){
                trade.setTradeId(UUID.randomUUID().toString());
                trade.setBuySell(trade.getBuySell().equals("BUY")? "SELL": "BUY");
            }

            int[] rowsInserted = tradeRepository.updateTrade(tradeList);
            int totalRowsInserted = 0;

            for(int row: rowsInserted){
                if(row == 1)
                    ++totalRowsInserted;
            }

            if(totalRowsInserted == tradeCount)
                return new CustomResponse("success", tradeList);
            else
                return new CustomResponse("fail", null);
        }

    }

}
