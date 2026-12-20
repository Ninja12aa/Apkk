package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectPreconditions.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2385i {
    public static void a(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            String strValueOf = String.valueOf(obj);
            throw new NullPointerException(androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 26, "null value in entry: ", strValueOf, "=null"));
        }
        String strValueOf2 = String.valueOf(obj2);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
        sb2.append("null key in entry: null=");
        sb2.append(strValueOf2);
        throw new NullPointerException(sb2.toString());
    }

    public static void b(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 40);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }
}
