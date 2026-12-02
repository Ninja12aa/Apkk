package com.huawei.location.lite.common.util.coordinateconverter;

import com.huawei.location.lite.common.log.LogLocation;

/* loaded from: classes5.dex */
public class CoordinateTransform {
    private static final int GCJ02TO84 = 0;
    private static final int GPS84TO02 = 1;
    private static final int ONE = 1;
    private static final String TAG = "CoordinateTransform";
    private static final int TWO = 2;
    private static final int ZERO = 0;

    public static LatLon convertCoord(double d, double d2, int i) {
        if (i == 1) {
            return gps84ToGcj02(d, d2);
        }
        LogLocation.e(TAG, "coordType is not 84");
        return null;
    }

    private static LatLon gps84ToGcj02(double d, double d2) {
        return transform(d, d2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static LatLon transform(double d, double d2, int i) {
        String str;
        LatLon latLon = new LatLon();
        double[] dArr = new double[0];
        try {
            dArr = i == 1 ? Transform.wgs84to02Native(d, d2) : Transform.gcj02to84Native(d, d2);
        } catch (Error unused) {
            str = "transform Native method error";
            LogLocation.e(TAG, str);
            if (dArr.length < 2) {
            }
        } catch (Exception unused2) {
            str = "transform Native method exception";
            LogLocation.e(TAG, str);
            if (dArr.length < 2) {
            }
        }
        if (dArr.length < 2) {
            LogLocation.e(TAG, "transform doubles length exception");
            return null;
        }
        latLon.setLatitude(dArr[0]);
        latLon.setLongitude(dArr[1]);
        LogLocation.i(TAG, "transform ok");
        return latLon;
    }
}
