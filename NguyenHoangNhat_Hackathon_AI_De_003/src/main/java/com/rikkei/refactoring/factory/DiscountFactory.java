package com.rikkei.refactoring.factory;

import com.rikkei.refactoring.strategy.*;

public class DiscountFactory {

    public static DiscountStrategy getStrategy(String code){

        if(code==null)
            return new NoDiscount();

        switch (code){

            case "STUDENT":
                return new StudentDiscount();

            case "FESTIVAL":
                return new FestivalDiscount();

            default:
                return new NoDiscount();

        }

    }

}