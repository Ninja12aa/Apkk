package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
enum Chars$LexicographicalComparator implements Comparator<char[]> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(char[] cArr, char[] cArr2) {
        int iMin = Math.min(cArr.length, cArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = cArr[i10] - cArr2[i10];
            if (i11 != 0) {
                return i11;
            }
        }
        return cArr.length - cArr2.length;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Chars.lexicographicalComparator()";
    }
}
