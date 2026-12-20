package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzhh {
    static void zza(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        String obj3 = obj.toString();
        StringBuilder sb2 = new StringBuilder(obj3.length() + 26);
        sb2.append("null value in entry: ");
        sb2.append(obj3);
        sb2.append("=null");
        throw new NullPointerException(sb2.toString());
    }
}
