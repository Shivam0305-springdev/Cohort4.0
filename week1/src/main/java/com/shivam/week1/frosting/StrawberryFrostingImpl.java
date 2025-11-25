package com.shivam.week1.frosting;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("strawberryFrosting")
public class StrawberryFrostingImpl implements Frosting {
    @Override
    public String getFrostingType() {
        return "Strawberry Frosting Applied🍓🍓";
    }
}
