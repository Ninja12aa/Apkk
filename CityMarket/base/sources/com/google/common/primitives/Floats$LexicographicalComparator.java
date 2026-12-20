package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
enum Floats$LexicographicalComparator implements Comparator<float[]> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(float[] fArr, float[] fArr2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iCompare = Float.compare(fArr[i10], fArr2[i10]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return fArr.length - fArr2.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Floats.lexicographicalComparator()";
    }
}
