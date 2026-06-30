package com.rikkei.refactoring.factory;

import com.rikkei.refactoring.strategy.*;

public class SeatStrategyFactory {

    public static SeatPricingStrategy getStrategy(String type){

        switch (type){

            case "VIP":
                return new VipSeatStrategy();

            case "SWEETBOX":
                return new SweetBoxSeatStrategy();

            default:
                return new NormalSeatStrategy();
        }
    }

}