package com.vinebazaar.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class IDGenerator {

    private static final Random random = new Random();
    private static final String PREFIX = "VBORD"; 

    public static String generateOrderID() {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        int randomSuffix = 100 + random.nextInt(900);
        return PREFIX + timestamp + randomSuffix;
    }
}
