package org.sujin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@org.springframework.stereotype.Service
public class Service {

    private static final Logger logger = LoggerFactory.getLogger(Service.class);

    @Autowired
    TradeRepository tradeRepository;

    public List<Trade> tradeListService(LocalDate tradeDate, String symbol, int limit){

        return tradeRepository.findTradeByDateAndSymbol(tradeDate, symbol, limit);

    }

    public int processTradeService(Trade trade){

        trade.setTradeId(UUID.randomUUID().toString());
        trade.setTradeDate(LocalDate.now());

        return tradeRepository.insertTrade(trade);

    }

}
