package com.google.android.gms.common;

import java.util.Arrays;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class o extends n {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f7515e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f7515e = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.n
    public final byte[] F0() {
        return this.f7515e;
    }
}
