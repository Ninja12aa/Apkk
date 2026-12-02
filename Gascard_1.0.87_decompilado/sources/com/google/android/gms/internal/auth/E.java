package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E extends G {

    /* renamed from: Q, reason: collision with root package name */
    public final int f6559Q;

    public E(byte[] bArr, int i6) {
        super(bArr);
        G.g(0, i6, bArr.length);
        this.f6559Q = i6;
    }

    @Override // com.google.android.gms.internal.auth.G
    public final byte d(int i6) {
        int i7 = this.f6559Q;
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.i(i6, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "Index > length: ", ", "));
        }
        return this.f6565L[i6];
    }

    @Override // com.google.android.gms.internal.auth.G
    public final byte e(int i6) {
        return this.f6565L[i6];
    }

    @Override // com.google.android.gms.internal.auth.G
    public final int f() {
        return this.f6559Q;
    }
}
