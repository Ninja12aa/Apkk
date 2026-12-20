package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
enum Doubles$LexicographicalComparator implements Comparator<double[]> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(double[] dArr, double[] dArr2) {
        int iMin = Math.min(dArr.length, dArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iCompare = Double.compare(dArr[i10], dArr2[i10]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return dArr.length - dArr2.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Doubles.lexicographicalComparator()";
    }
}
