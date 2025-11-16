package org.sujin;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TradeRepository {

    private final JdbcTemplate jdbcTemplate;

    public TradeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Trade> findTradeByDateAndSymbol(LocalDate tradeDate, String symbol, int limit){
        return jdbcTemplate.query("SELECT * FROM trades WHERE tradeDate=? AND symbol=? ORDER BY RANDOM() LIMIT ?", new Object[]{tradeDate, symbol, limit}, new ResultSetExtractor<List<Trade>>(){
            @Override
            public List<Trade> extractData(ResultSet rs) throws SQLException{
                List<Trade> tradeList = new ArrayList<>();
                while(rs.next()){
                    Trade trade = new Trade(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getDate(5).toLocalDate());
                    tradeList.add(trade);
                }
                return tradeList;
            }
        });
    }

    public int insertTrade(Trade trade){

        return jdbcTemplate.update("INSERT INTO trades VALUES (?, ?, ?, ?, ?)", trade.getTradeId(), trade.getSymbol(), trade.getBuySell(), trade.getQty(), trade.getTradeDate());

    }

}
