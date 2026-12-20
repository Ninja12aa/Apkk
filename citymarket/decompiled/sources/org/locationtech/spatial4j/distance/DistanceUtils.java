package org.locationtech.spatial4j.distance;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;

/* loaded from: classes3.dex */
public class DistanceUtils {
    public static final double DEGREES_TO_RADIANS = 0.017453292519943295d;
    public static final double DEG_180_AS_RADS = 3.141592653589793d;

    @Deprecated
    public static final double DEG_225_AS_RADS = 3.9269908169872414d;

    @Deprecated
    public static final double DEG_270_AS_RADS = 4.71238898038469d;

    @Deprecated
    public static final double DEG_45_AS_RADS = 0.7853981633974483d;
    public static final double DEG_90_AS_RADS = 1.5707963267948966d;
    public static final double DEG_TO_KM = 111.19507973436875d;
    public static final double EARTH_EQUATORIAL_RADIUS_KM = 6378.137d;
    public static final double EARTH_EQUATORIAL_RADIUS_MI = 3963.190590429304d;
    public static final double EARTH_MEAN_RADIUS_KM = 6371.0087714d;
    public static final double EARTH_MEAN_RADIUS_MI = 3958.7613145272735d;
    public static final double KM_TO_DEG = 0.008993203677616635d;
    public static final double KM_TO_MILES = 0.621371192d;
    public static final double MILES_TO_KM = 1.6093440006146922d;
    public static final double RADIANS_TO_DEGREES = 57.29577951308232d;

    @Deprecated
    public static final double SIN_45_AS_RADS = Math.sin(0.7853981633974483d);

    private DistanceUtils() {
    }

    public static Rectangle calcBoxByDistFromPtDEG(double d10, double d11, double d12, SpatialContext spatialContext, Rectangle rectangle) {
        double d13;
        double d14;
        double d15;
        double d16;
        if (d12 == 0.0d) {
            d15 = d10;
            d16 = d15;
            d13 = d11;
            d14 = d13;
        } else {
            double d17 = -180.0d;
            double d18 = 180.0d;
            if (d12 >= 180.0d) {
                d13 = -180.0d;
                d14 = 180.0d;
                d15 = -90.0d;
                d16 = 90.0d;
            } else {
                double d19 = d10 + d12;
                double d20 = d10 - d12;
                if (d19 >= 90.0d || d20 <= -90.0d) {
                    if (d19 <= 90.0d && d20 >= -90.0d) {
                        d17 = normLonDEG(d11 - 90.0d);
                        d18 = normLonDEG(d11 + 90.0d);
                    }
                    if (d19 > 90.0d) {
                        d19 = 90.0d;
                    }
                    d13 = d17;
                    d14 = d18;
                    if (d20 < -90.0d) {
                        d15 = -90.0d;
                        d16 = d19;
                    }
                } else {
                    double calcBoxByDistFromPt_deltaLonDEG = calcBoxByDistFromPt_deltaLonDEG(d10, d11, d12);
                    double normLonDEG = normLonDEG(d11 - calcBoxByDistFromPt_deltaLonDEG);
                    d14 = normLonDEG(d11 + calcBoxByDistFromPt_deltaLonDEG);
                    d13 = normLonDEG;
                }
                d16 = d19;
                d15 = d20;
            }
        }
        if (rectangle == null) {
            return spatialContext.makeRectangle(d13, d14, d15, d16);
        }
        rectangle.reset(d13, d14, d15, d16);
        return rectangle;
    }

    public static double calcBoxByDistFromPt_deltaLonDEG(double d10, double d11, double d12) {
        if (d12 == 0.0d) {
            return 0.0d;
        }
        double asin = Math.asin(Math.sin(toRadians(d12)) / Math.cos(toRadians(d10)));
        if (Double.isNaN(asin)) {
            return 90.0d;
        }
        return toDegrees(asin);
    }

    public static double calcBoxByDistFromPt_latHorizAxisDEG(double d10, double d11, double d12) {
        if (d12 == 0.0d) {
            return d10;
        }
        if (d10 + d12 >= 90.0d) {
            return 90.0d;
        }
        if (d10 - d12 <= -90.0d) {
            return -90.0d;
        }
        double asin = Math.asin(Math.sin(toRadians(d10)) / Math.cos(toRadians(d12)));
        if (!Double.isNaN(asin)) {
            return toDegrees(asin);
        }
        if (d10 > 0.0d) {
            return 90.0d;
        }
        if (d10 < 0.0d) {
            return -90.0d;
        }
        return d10;
    }

    public static double calcLonDegreesAtLat(double d10, double d11) {
        double radians = toRadians(d11);
        double radians2 = toRadians(d10);
        double cos = Math.cos(radians);
        double cos2 = Math.cos(radians2);
        double sin = Math.sin(radians);
        double sin2 = Math.sin(radians2);
        return toDegrees(Math.atan2(sin * cos2, cos * (1.0d - (sin2 * sin2))));
    }

    public static double degrees2Dist(double d10, double d11) {
        return radians2Dist(toRadians(d10), d11);
    }

    public static double dist2Degrees(double d10, double d11) {
        return toDegrees(dist2Radians(d10, d11));
    }

    public static double dist2Radians(double d10, double d11) {
        return d10 / d11;
    }

    public static double distHaversineRAD(double d10, double d11, double d12, double d13) {
        if (d10 == d12 && d11 == d13) {
            return 0.0d;
        }
        double sin = Math.sin((d11 - d13) * 0.5d);
        double sin2 = Math.sin((d10 - d12) * 0.5d);
        double cos = (sin2 * sin2) + (Math.cos(d10) * Math.cos(d12) * sin * sin);
        if (cos > 1.0d) {
            cos = 1.0d;
        }
        return Math.atan2(Math.sqrt(cos), Math.sqrt(1.0d - cos)) * 2.0d;
    }

    public static double distLawOfCosinesRAD(double d10, double d11, double d12, double d13) {
        if (d10 == d12 && d11 == d13) {
            return 0.0d;
        }
        double sin = (Math.sin(d10) * Math.sin(d12)) + (Math.cos(d10) * Math.cos(d12) * Math.cos(d13 - d11));
        if (sin < -1.0d) {
            return 3.141592653589793d;
        }
        if (sin >= 1.0d) {
            return 0.0d;
        }
        return Math.acos(sin);
    }

    @Deprecated
    public static double distSquaredCartesian(double[] dArr, double[] dArr2) {
        double d10 = 0.0d;
        for (int i10 = 0; i10 < dArr.length; i10++) {
            double d11 = dArr[i10] - dArr2[i10];
            d10 += d11 * d11;
        }
        return d10;
    }

    public static double distVincentyRAD(double d10, double d11, double d12, double d13) {
        if (d10 == d12 && d11 == d13) {
            return 0.0d;
        }
        double cos = Math.cos(d10);
        double cos2 = Math.cos(d12);
        double sin = Math.sin(d10);
        double sin2 = Math.sin(d12);
        double d14 = d13 - d11;
        double cos3 = Math.cos(d14);
        double sin3 = Math.sin(d14) * cos2;
        double d15 = (cos * sin2) - ((sin * cos2) * cos3);
        return Math.atan2(Math.sqrt((sin3 * sin3) + (d15 * d15)), (sin * sin2) + (cos * cos2 * cos3));
    }

    public static double normLatDEG(double d10) {
        if (d10 >= -90.0d && d10 <= 90.0d) {
            return d10;
        }
        double abs = Math.abs((d10 + 90.0d) % 360.0d);
        if (abs > 180.0d) {
            abs = 360.0d - abs;
        }
        return abs - 90.0d;
    }

    public static double normLonDEG(double d10) {
        if (d10 >= -180.0d && d10 <= 180.0d) {
            return d10;
        }
        double d11 = (d10 + 180.0d) % 360.0d;
        if (d11 < 0.0d) {
            return d11 + 180.0d;
        }
        if (d11 != 0.0d || d10 <= 0.0d) {
            return d11 - 180.0d;
        }
        return 180.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        r1 = r1 - 3.141592653589793d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        if (r1 < 0.0d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x005e, code lost:
    
        if (r1 < 0.0d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0060, code lost:
    
        r1 = r1 + 3.141592653589793d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Point pointOnBearingRAD(double d10, double d11, double d12, double d13, SpatialContext spatialContext, Point point) {
        double cos = Math.cos(d12);
        double cos2 = Math.cos(d10);
        double sin = Math.sin(d12);
        double sin2 = Math.sin(d10);
        double cos3 = (sin2 * cos) + (cos2 * sin * Math.cos(d13));
        double asin = Math.asin(cos3);
        double atan2 = d11 + Math.atan2(Math.sin(d13) * sin * cos2, cos - (sin2 * cos3));
        if (atan2 > 3.141592653589793d) {
            atan2 = (3.141592653589793d - (atan2 - 3.141592653589793d)) * (-1.0d);
        } else if (atan2 < -3.141592653589793d) {
            atan2 = atan2 + 3.141592653589793d + 3.141592653589793d;
        }
        if (asin > 1.5707963267948966d) {
            asin = 1.5707963267948966d - (asin - 1.5707963267948966d);
        } else if (asin < -1.5707963267948966d) {
            asin = (-1.5707963267948966d) - (asin + 1.5707963267948966d);
        }
        if (point == null) {
            return spatialContext.makePoint(atan2, asin);
        }
        point.reset(atan2, asin);
        return point;
    }

    public static double radians2Dist(double d10, double d11) {
        return d10 * d11;
    }

    public static double toDegrees(double d10) {
        return d10 * 57.29577951308232d;
    }

    public static double toRadians(double d10) {
        return d10 * 0.017453292519943295d;
    }

    @Deprecated
    public static double[] vectorBoxCorner(double[] dArr, double[] dArr2, double d10, boolean z10) {
        if (dArr2 == null || dArr2.length != dArr.length) {
            dArr2 = new double[dArr.length];
        }
        if (!z10) {
            d10 = -d10;
        }
        double d11 = SIN_45_AS_RADS * d10;
        for (int i10 = 0; i10 < dArr.length; i10++) {
            dArr2[i10] = dArr[i10] + d11;
        }
        return dArr2;
    }

    @Deprecated
    public static double vectorDistance(double[] dArr, double[] dArr2, double d10) {
        return vectorDistance(dArr, dArr2, d10, (d10 == 0.0d || d10 == 1.0d || d10 == 2.0d) ? Double.NaN : 1.0d / d10);
    }

    @Deprecated
    public static double vectorDistance(double[] dArr, double[] dArr2, double d10, double d11) {
        int i10 = 0;
        double d12 = 0.0d;
        if (d10 == 0.0d) {
            double d13 = 0.0d;
            while (i10 < dArr.length) {
                d13 += dArr[i10] - dArr2[i10] == 0.0d ? 0.0d : 1.0d;
                i10++;
            }
            return d13;
        }
        if (d10 == 1.0d) {
            while (i10 < dArr.length) {
                d12 += Math.abs(dArr[i10] - dArr2[i10]);
                i10++;
            }
        } else {
            if (d10 == 2.0d) {
                return Math.sqrt(distSquaredCartesian(dArr, dArr2));
            }
            if (d10 != 2.147483647E9d && !Double.isInfinite(d10)) {
                while (i10 < dArr.length) {
                    d12 += Math.pow(dArr[i10] - dArr2[i10], d10);
                    i10++;
                }
                return Math.pow(d12, d11);
            }
            while (i10 < dArr.length) {
                d12 = Math.max(d12, Math.max(dArr[i10], dArr2[i10]));
                i10++;
            }
        }
        return d12;
    }
}
