package com.google.common.collect;

/* JADX INFO: compiled from: ObjectArrays.java */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    private S() {
    }

    public static void a(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                StringBuilder sb2 = new StringBuilder(20);
                sb2.append("at index ");
                sb2.append(i11);
                throw new NullPointerException(sb2.toString());
            }
        }
    }
}
