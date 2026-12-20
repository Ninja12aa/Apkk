package org.locationtech.spatial4j.io;

import org.locationtech.spatial4j.exception.InvalidShapeException;

@Deprecated
/* loaded from: classes3.dex */
public class ParseUtils {
    private ParseUtils() {
    }

    public static final double[] parseLatitudeLongitude(String str) {
        return parseLatitudeLongitude(null, str);
    }

    public static String[] parsePoint(String[] strArr, String str, int i10) {
        if (strArr == null || strArr.length != i10) {
            strArr = new String[i10];
        }
        int indexOf = str.indexOf(44);
        int i11 = 0;
        if (indexOf == -1 && i10 == 1 && str.length() > 0) {
            strArr[0] = str.trim();
            i11 = 1;
        } else if (indexOf > 0) {
            int i12 = indexOf;
            int i13 = 0;
            int i14 = 0;
            while (i13 < i10) {
                while (i14 < indexOf && str.charAt(i14) == ' ') {
                    i14++;
                }
                while (indexOf > i14 && str.charAt(indexOf - 1) == ' ') {
                    indexOf--;
                }
                if (i14 == indexOf) {
                    break;
                }
                strArr[i13] = str.substring(i14, indexOf);
                i14 = i12 + 1;
                i12 = str.indexOf(44, i14);
                indexOf = i12 == -1 ? str.length() : i12;
                i13++;
            }
            i11 = i13;
        }
        if (i11 == i10) {
            return strArr;
        }
        throw new InvalidShapeException("incompatible dimension (" + i10 + ") and values (" + str + ").  Only " + i11 + " values specified");
    }

    public static double[] parsePointDouble(double[] dArr, String str, int i10) {
        if (dArr == null || dArr.length != i10) {
            dArr = new double[i10];
        }
        int indexOf = str.indexOf(44);
        int i11 = 0;
        if (indexOf == -1 && i10 == 1 && str.length() > 0) {
            dArr[0] = Double.parseDouble(str.trim());
            i11 = 1;
        } else if (indexOf > 0) {
            int i12 = indexOf;
            int i13 = 0;
            int i14 = 0;
            while (i13 < i10) {
                while (i14 < indexOf && str.charAt(i14) == ' ') {
                    i14++;
                }
                while (indexOf > i14 && str.charAt(indexOf - 1) == ' ') {
                    indexOf--;
                }
                if (i14 == indexOf) {
                    break;
                }
                dArr[i13] = Double.parseDouble(str.substring(i14, indexOf));
                i14 = i12 + 1;
                i12 = str.indexOf(44, i14);
                indexOf = i12 == -1 ? str.length() : i12;
                i13++;
            }
            i11 = i13;
        }
        if (i11 == i10) {
            return dArr;
        }
        throw new InvalidShapeException("incompatible dimension (" + i10 + ") and values (" + str + ").  Only " + i11 + " values specified");
    }

    public static final double[] parseLatitudeLongitude(double[] dArr, String str) {
        double[] parsePointDouble = parsePointDouble(dArr, str, 2);
        double d10 = parsePointDouble[0];
        if (d10 < -90.0d || d10 > 90.0d) {
            throw new InvalidShapeException("Invalid latitude: latitudes are range -90 to 90: provided lat: [" + parsePointDouble[0] + "]");
        }
        double d11 = parsePointDouble[1];
        if (d11 >= -180.0d && d11 <= 180.0d) {
            return parsePointDouble;
        }
        throw new InvalidShapeException("Invalid longitude: longitudes are range -180 to 180: provided lon: [" + parsePointDouble[1] + "]");
    }
}
