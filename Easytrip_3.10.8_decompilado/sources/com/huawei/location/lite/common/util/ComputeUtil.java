package com.huawei.location.lite.common.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/* loaded from: classes5.dex */
public class ComputeUtil {
    public static final int COMPUTE_ACCURACY = 13;
    private static final DecimalFormat DECIMAL_FORMAT;

    static {
        DecimalFormat decimalFormat = new DecimalFormat("#");
        DECIMAL_FORMAT = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
    }

    public static double add(double d, double d2) {
        return new BigDecimal(String.valueOf(d)).add(new BigDecimal(String.valueOf(d2))).setScale(13, 4).doubleValue();
    }

    public static double divide(double d, double d2) {
        return new BigDecimal(String.valueOf(d)).divide(new BigDecimal(String.valueOf(d2)), 13, 4).doubleValue();
    }

    public static long double2Long(double d) {
        return Long.parseLong(DECIMAL_FORMAT.format(new BigDecimal(String.valueOf(d))));
    }

    public static double multiply(double d, double d2) {
        return new BigDecimal(String.valueOf(d)).multiply(new BigDecimal(String.valueOf(d2))).setScale(13, 4).doubleValue();
    }

    public static double multiply(double[] dArr) {
        if (dArr == null) {
            return 0.0d;
        }
        double d = 1.0d;
        for (double d2 : dArr) {
            d = multiply(d, d2);
        }
        return d;
    }

    public static double subtract(double d, double d2) {
        return new BigDecimal(String.valueOf(d)).subtract(new BigDecimal(String.valueOf(d2))).setScale(13, 4).doubleValue();
    }
}
