package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;
import p227o5.C3127d;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2069i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f18826a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18827b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2059h f18828c;

    public final void a(String str, C3127d c3127d) {
        int i10 = this.f18827b + 1;
        Object[] objArr = this.f18826a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f18826a = Arrays.copyOf(objArr, C1999b.a(length, i11));
        }
        Object[] objArr2 = this.f18826a;
        int i12 = this.f18827b;
        int i13 = i12 + i12;
        objArr2[i13] = str;
        objArr2[i13 + 1] = c3127d;
        this.f18827b = i12 + 1;
    }
}
