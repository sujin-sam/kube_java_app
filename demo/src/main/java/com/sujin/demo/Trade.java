package com.sujin.demo;

import java.sql.Date;
import java.time.LocalDate;

public class Trade {

    private String tradeId;
    private String symbol;
    private String buySell;
    private double qty;
    private LocalDate tradeDate;

    public Trade(){}

    public Trade(String tradeId, String symbol, String buySell, double qty, LocalDate tradeDate){

        this.tradeId = tradeId;
        this.symbol = symbol;
        this.buySell = buySell;
        this.qty = qty;
        this.tradeDate = tradeDate;

    }

    public String getTradeId(){
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getBuySell() {
        return buySell;
    }

    public void setBuySell(String buySell) {
        this.buySell = buySell;
    }

    public double getQty() {
        return qty;
    }

    public void setQty(double qty) {
        this.qty = qty;
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }

}
