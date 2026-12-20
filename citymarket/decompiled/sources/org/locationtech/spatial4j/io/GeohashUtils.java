package org.locationtech.spatial4j.io;

import java.util.Arrays;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;

/* loaded from: classes3.dex */
public class GeohashUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final char[] BASE_32;
    private static final int[] BASE_32_IDX;
    private static final int[] BITS;
    public static final int MAX_PRECISION = 24;
    private static final double[] hashLenToLatHeight;
    private static final double[] hashLenToLonWidth;

    static {
        char[] cArr = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        BASE_32 = cArr;
        BITS = new int[]{16, 8, 4, 2, 1};
        boolean z10 = false;
        int[] iArr = new int[(cArr[cArr.length - 1] - cArr[0]) + 1];
        BASE_32_IDX = iArr;
        Arrays.fill(iArr, -500);
        int i10 = 0;
        while (true) {
            char[] cArr2 = BASE_32;
            if (i10 >= cArr2.length) {
                break;
            }
            BASE_32_IDX[cArr2[i10] - cArr2[0]] = i10;
            i10++;
        }
        double[] dArr = new double[25];
        hashLenToLatHeight = dArr;
        double[] dArr2 = new double[25];
        hashLenToLonWidth = dArr2;
        dArr[0] = 180.0d;
        dArr2[0] = 360.0d;
        for (int i11 = 1; i11 <= 24; i11++) {
            double[] dArr3 = hashLenToLatHeight;
            int i12 = i11 - 1;
            dArr3[i11] = dArr3[i12] / (z10 ? 8 : 4);
            double[] dArr4 = hashLenToLonWidth;
            dArr4[i11] = dArr4[i12] / (z10 ? 4 : 8);
            z10 = !z10;
        }
    }

    private GeohashUtils() {
    }

    public static Point decode(String str, SpatialContext spatialContext) {
        Rectangle decodeBoundary = decodeBoundary(str, spatialContext);
        return spatialContext.makePoint((decodeBoundary.getMinX() + decodeBoundary.getMaxX()) / 2.0d, (decodeBoundary.getMinY() + decodeBoundary.getMaxY()) / 2.0d);
    }

    public static Rectangle decodeBoundary(String str, SpatialContext spatialContext) {
        boolean z10 = true;
        double d10 = -90.0d;
        double d11 = 90.0d;
        double d12 = -180.0d;
        double d13 = 180.0d;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt >= 'A' && charAt <= 'Z') {
                charAt = (char) (charAt + PolyshapeWriter.KEY_SEPERATOR);
            }
            int i11 = BASE_32_IDX[charAt - BASE_32[0]];
            for (int i12 : BITS) {
                int i13 = i12 & i11;
                if (z10) {
                    if (i13 != 0) {
                        d12 = (d12 + d13) / 2.0d;
                    } else {
                        d13 = (d13 + d12) / 2.0d;
                    }
                } else if (i13 != 0) {
                    d10 = (d10 + d11) / 2.0d;
                } else {
                    d11 = (d10 + d11) / 2.0d;
                }
                z10 = !z10;
            }
        }
        return spatialContext.makeRectangle(d12, d13, d10, d11);
    }

    public static String encodeLatLon(double d10, double d11) {
        return encodeLatLon(d10, d11, 12);
    }

    public static String[] getSubGeohashes(String str) {
        String[] strArr = new String[BASE_32.length];
        int i10 = 0;
        while (true) {
            char[] cArr = BASE_32;
            if (i10 >= cArr.length) {
                return strArr;
            }
            strArr[i10] = str + cArr[i10];
            i10++;
        }
    }

    public static double[] lookupDegreesSizeForHashLen(int i10) {
        return new double[]{hashLenToLatHeight[i10], hashLenToLonWidth[i10]};
    }

    public static int lookupHashLenForWidthHeight(double d10, double d11) {
        for (int i10 = 1; i10 < 24; i10++) {
            double d12 = hashLenToLatHeight[i10];
            double d13 = hashLenToLonWidth[i10];
            if (d12 < d11 && d13 < d10) {
                return i10;
            }
        }
        return 24;
    }

    public static String encodeLatLon(double d10, double d11, int i10) {
        int i11;
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        StringBuilder sb2 = new StringBuilder(i10);
        boolean z10 = true;
        while (true) {
            int i12 = 0;
            while (sb2.length() < i10) {
                if (z10) {
                    double d12 = (dArr2[0] + dArr2[1]) / 2.0d;
                    if (d11 > d12) {
                        i12 |= BITS[i11];
                        dArr2[0] = d12;
                    } else {
                        dArr2[1] = d12;
                    }
                } else {
                    double d13 = (dArr[0] + dArr[1]) / 2.0d;
                    if (d10 > d13) {
                        i12 |= BITS[i11];
                        dArr[0] = d13;
                    } else {
                        dArr[1] = d13;
                    }
                }
                z10 = !z10;
                i11 = i11 < 4 ? i11 + 1 : 0;
            }
            return sb2.toString();
            sb2.append(BASE_32[i12]);
        }
    }
}
