package com.sujin.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.ZoneId;
import java.sql.Date;
import java.util.List;

@Repository
public class TradeRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public int[] updateTrade(List<Trade> tradeList){

        String sql = "INSERT INTO opposite_trades VALUES(?, ?, ?, ?, ?)";

        return jdbcTemplate.batchUpdate(sql, new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                Trade trade = tradeList.get(i);
                ps.setString(1, trade.getTradeId());
                ps.setString(2, trade.getSymbol());
                ps.setString(3, trade.getBuySell());
                ps.setDouble(4, trade.getQty());
                ps.setDate(5, Date.valueOf(trade.getTradeDate()));
            }

            @Override
            public int getBatchSize() {
                return tradeList.size();
            }
        });

    }

}
