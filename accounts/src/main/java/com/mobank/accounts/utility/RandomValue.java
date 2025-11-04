package com.mobank.accounts.utility;

import java.util.Random;

public class RandomValue {
    private  RandomValue() {}

    public static Long randomAccountNumber() {
        var random = new Random();
        return  1_00_00_00_000L + random.nextLong(90_00_00_000);
    }
}
