package com.example.springboot.drools.services;

import com.example.springboot.drools.model.Employee;
import com.example.springboot.drools.model.PayScale;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DroolService {

    @Autowired
    private KieSession kieSession;

    public PayScale getPayScale(Employee employee) {
        PayScale pay = new PayScale();
        kieSession.insert(employee);
        kieSession.setGlobal("pay", pay);
        kieSession.fireAllRules();
        kieSession.dispose();
        return pay;
    }

}
