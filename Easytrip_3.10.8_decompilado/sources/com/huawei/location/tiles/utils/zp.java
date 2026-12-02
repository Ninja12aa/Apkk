package com.huawei.location.tiles.utils;

import com.huawei.location.lite.common.log.LogLocation;

/* loaded from: classes5.dex */
public class zp {
    private Long Vw;
    private d2 yn;

    public zp(Long l, d2 d2Var) {
        this.Vw = l;
        this.yn = d2Var;
    }

    public Long[] yn() {
        double[] dArr;
        d2 yn = E5.yn(this.Vw.longValue());
        d2 d2Var = this.yn;
        double d = yn.Vw;
        double d2 = d2Var.Vw;
        double radians = Math.toRadians(yn.yn);
        double radians2 = Math.toRadians(d2Var.yn);
        double radians3 = Math.toRadians(d2 - d);
        double degrees = (Math.toDegrees(Math.atan2(Math.sin(radians3) * Math.cos(radians2), (Math.cos(radians) * Math.sin(radians2)) - ((Math.sin(radians) * Math.cos(radians2)) * Math.cos(radians3)))) + 360.0d) % 360.0d;
        double d3 = 0.0d;
        if (degrees < 0.0d || degrees > 360.0d) {
            LogLocation.i("TileIdPrediction", "illegal degree, return null");
            dArr = new double[0];
        } else if (0.0d > degrees || degrees >= 90.0d) {
            dArr = (90.0d > degrees || degrees >= 180.0d) ? (180.0d > degrees || degrees >= 270.0d) ? new double[]{270.0d, 315.0d, 360.0d} : new double[]{180.0d, 225.0d, 270.0d} : new double[]{90.0d, 135.0d, 180.0d};
        } else {
            dArr = new double[]{0.0d, 45.0d, 90.0d};
        }
        int length = dArr.length;
        d2[] d2VarArr = new d2[length];
        int i = 0;
        while (i < dArr.length) {
            double d4 = yn.Vw;
            double d5 = yn.yn;
            double radians4 = Math.toRadians(dArr[i]);
            double sin = Math.sin(radians4);
            double cos = Math.cos(radians4);
            double tan = Math.tan(Math.toRadians(d5)) * 0.996647189336d;
            double sqrt = 1.0d / Math.sqrt((tan * tan) + 1.0d);
            double d6 = tan * sqrt;
            double atan2 = Math.atan2(tan, cos);
            double d7 = sqrt * sin;
            double d8 = d7 * d7;
            double d9 = 1.0d - d8;
            double d10 = (2.723316066819453E11d * d9) / 4.0408299984087055E13d;
            double d11 = (d10 / 1024.0d) * ((d10 * (((74.0d - (47.0d * d10)) * d10) - 128.0d)) + 256.0d);
            double d12 = 500.0d / ((((d10 / 16384.0d) * (((((320.0d - (175.0d * d10)) * d10) - 768.0d) * d10) + 4096.0d)) + 1.0d) * 6356752.3142d);
            double d13 = d3;
            double d14 = d13;
            double d15 = d14;
            double d16 = 6.283185307179586d;
            double d17 = d12;
            while (Math.abs(d17 - d16) > 1.0E-12d) {
                d15 = Math.cos((atan2 * 2.0d) + d17);
                d14 = Math.sin(d17);
                d13 = Math.cos(d17);
                d16 = d17;
                d17 = d12 + (d11 * d14 * (d15 + ((d11 / 4.0d) * (((((2.0d * d15) * d15) - 1.0d) * d13) - ((((d11 / 6.0d) * d15) * (((d14 * 4.0d) * d14) - 3.0d)) * (((4.0d * d15) * d15) - 3.0d))))));
            }
            double d18 = d6 * d14;
            double d19 = sqrt * d13;
            double d20 = d18 - (d19 * cos);
            double d21 = 2.095506665E-4d * d9 * (((4.0d - (d9 * 3.0d)) * 0.003352810664d) + 4.0d);
            d2VarArr[i] = new d2(Math.toDegrees(Math.atan2((d6 * d13) + (sqrt * d14 * cos), Math.sqrt(d8 + (d20 * d20)) * 0.996647189336d)), d4 + Math.toDegrees(Math.atan2(d14 * sin, d19 - (d18 * cos)) - ((((1.0d - d21) * 0.003352810664d) * d7) * (d17 + ((d14 * d21) * (d15 + ((d21 * d13) * (((2.0d * d15) * d15) - 1.0d))))))));
            i++;
            d3 = 0.0d;
        }
        Long[] lArr = new Long[length];
        for (int i2 = 0; i2 < length; i2++) {
            d2 d2Var2 = d2VarArr[i2];
            lArr[i2] = Long.valueOf(com.huawei.location.activity.model.Vw.yn(d2Var2.Vw, d2Var2.yn, 15));
        }
        return lArr;
    }
}
