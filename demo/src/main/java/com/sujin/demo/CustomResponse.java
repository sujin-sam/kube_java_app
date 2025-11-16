package com.sujin.demo;

import java.util.List;

public class CustomResponse {

    private String status;
    private List<Trade> data;

    public CustomResponse(String status, List<Trade> data){

        this.status = status;
        this.data = data;

    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Trade> getData() {
        return data;
    }

    public void setData(List<Trade> data) {
        this.data = data;
    }

}
