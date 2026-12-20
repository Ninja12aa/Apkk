package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
enum Booleans$LexicographicalComparator implements Comparator<boolean[]> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(boolean[] zArr, boolean[] zArr2) {
        int iMin = Math.min(zArr.length, zArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            boolean z10 = zArr[i10];
            int i11 = z10 == zArr2[i10] ? 0 : z10 ? 1 : -1;
            if (i11 != 0) {
                return i11;
            }
        }
        return zArr.length - zArr2.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Booleans.lexicographicalComparator()";
    }
}
