package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.h7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2067h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2046f6 f18824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2046f6 f18825c;

    public /* synthetic */ C2067h7(String str, G6 g10) {
        C2046f6 c2046f6 = new C2046f6();
        this.f18824b = c2046f6;
        this.f18825c = c2046f6;
        str.getClass();
        this.f18823a = str;
    }

    public final void a(Object obj, String str) {
        C2046f6 c2046f6 = new C2046f6();
        this.f18825c.f18808c = c2046f6;
        this.f18825c = c2046f6;
        c2046f6.f18807b = obj;
        c2046f6.f18806a = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f18823a);
        sb2.append('{');
        C2046f6 c2046f6 = this.f18824b.f18808c;
        String str = "";
        while (c2046f6 != null) {
            Object obj = c2046f6.f18807b;
            sb2.append(str);
            String str2 = c2046f6.f18806a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c2046f6 = c2046f6.f18808c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
