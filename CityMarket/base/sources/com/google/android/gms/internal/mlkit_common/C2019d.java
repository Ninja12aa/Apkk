package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2019d extends H8 {
    public C2019d() {
        super(4);
    }

    public final void b(Object obj) {
        obj.getClass();
        int i10 = this.f18658b + 1;
        Object[] objArr = this.f18657a;
        int length = objArr.length;
        if (length < i10) {
            this.f18657a = Arrays.copyOf(objArr, C1999b.a(length, i10));
            this.f18659c = false;
        } else if (this.f18659c) {
            this.f18657a = (Object[]) objArr.clone();
            this.f18659c = false;
        }
        Object[] objArr2 = this.f18657a;
        int i11 = this.f18658b;
        this.f18658b = i11 + 1;
        objArr2[i11] = obj;
    }
}
