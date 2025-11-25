package com.shivam.week1.syrup;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("strawberrySyrup")
public class StrawberrySyrupImpl implements Syrup {
    @Override
    public String getSyrupType() {
        return "Strawberry Syrup used...";
    }
}
