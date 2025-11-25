package com.shivam.week1.frosting;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("chocolateFrosting")
public class ChocolateFrostingImpl implements Frosting {
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting Applied 🍫🍫";
    }
}
