package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f17788a;

    static {
        byte[] bArr = new byte[0];
        f17788a = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C1771n1(bArr, 0, 0, false, null).H(0);
        } catch (C1603d2 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
