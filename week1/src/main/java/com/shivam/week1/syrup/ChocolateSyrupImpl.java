package com.shivam.week1.syrup;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("chocolateSyrup")
public class ChocolateSyrupImpl implements Syrup {
    @Override
    public String getSyrupType() {
        return "Chocolate Syrup used...";
    }
}
