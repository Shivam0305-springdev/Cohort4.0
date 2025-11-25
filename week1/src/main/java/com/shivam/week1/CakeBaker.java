package com.shivam.week1;

import com.shivam.week1.frosting.Frosting;
import com.shivam.week1.syrup.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class CakeBaker {

    private final Frosting frosting;

    private final Syrup syrup;

    public CakeBaker(@Qualifier("chocolateFrosting") Frosting frosting, @Qualifier("strawberrySyrup") Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake() {
        System.out.println("Cake Baked with frosting: " + this.frosting.getFrostingType() + " and syrup: " + this.syrup.getSyrupType());
    }
}
