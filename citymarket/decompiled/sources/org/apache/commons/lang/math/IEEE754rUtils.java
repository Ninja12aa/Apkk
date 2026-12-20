package org.apache.commons.lang.math;

/* loaded from: classes3.dex */
public class IEEE754rUtils {
    public static double max(double d10, double d11) {
        return Double.isNaN(d10) ? d11 : Double.isNaN(d11) ? d10 : Math.max(d10, d11);
    }

    public static double min(double d10, double d11) {
        return Double.isNaN(d10) ? d11 : Double.isNaN(d11) ? d10 : Math.min(d10, d11);
    }

    public static double max(double d10, double d11, double d12) {
        return max(max(d10, d11), d12);
    }

    public static double min(double d10, double d11, double d12) {
        return min(min(d10, d11), d12);
    }

    public static double max(double[] dArr) {
        if (dArr == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        if (dArr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        }
        double d10 = dArr[0];
        for (int i10 = 1; i10 < dArr.length; i10++) {
            d10 = max(dArr[i10], d10);
        }
        return d10;
    }

    public static double min(double[] dArr) {
        if (dArr == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        if (dArr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        }
        double d10 = dArr[0];
        for (int i10 = 1; i10 < dArr.length; i10++) {
            d10 = min(dArr[i10], d10);
        }
        return d10;
    }

    public static float max(float f10, float f11) {
        return Float.isNaN(f10) ? f11 : Float.isNaN(f11) ? f10 : Math.max(f10, f11);
    }

    public static float min(float f10, float f11) {
        return Float.isNaN(f10) ? f11 : Float.isNaN(f11) ? f10 : Math.min(f10, f11);
    }

    public static float max(float f10, float f11, float f12) {
        return max(max(f10, f11), f12);
    }

    public static float min(float f10, float f11, float f12) {
        return min(min(f10, f11), f12);
    }

    public static float max(float[] fArr) {
        if (fArr == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        if (fArr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        }
        float f10 = fArr[0];
        for (int i10 = 1; i10 < fArr.length; i10++) {
            f10 = max(fArr[i10], f10);
        }
        return f10;
    }

    public static float min(float[] fArr) {
        if (fArr == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        if (fArr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        }
        float f10 = fArr[0];
        for (int i10 = 1; i10 < fArr.length; i10++) {
            f10 = min(fArr[i10], f10);
        }
        return f10;
    }
}
