package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
enum Shorts$LexicographicalComparator implements Comparator<short[]> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(short[] sArr, short[] sArr2) {
        int iMin = Math.min(sArr.length, sArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = sArr[i10] - sArr2[i10];
            if (i11 != 0) {
                return i11;
            }
        }
        return sArr.length - sArr2.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Shorts.lexicographicalComparator()";
    }
}
