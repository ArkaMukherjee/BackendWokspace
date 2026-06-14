package com.example.springboot.drools.model;

import lombok.Data;

import java.io.Serializable;

@Data
public class PayScale implements Serializable {

    private long incentive;
    private Scale scale;

    public void setPayScale(long incentive, Scale scale) {
        this.incentive = incentive;
        this.scale = scale;
    }
}
