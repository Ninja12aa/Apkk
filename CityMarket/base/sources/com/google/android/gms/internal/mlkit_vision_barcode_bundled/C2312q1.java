package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2312q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f19299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19300b;

    static {
        Charset.forName("US-ASCII");
        f19299a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f19300b = bArr;
        ByteBuffer.wrap(bArr);
        J0 j10 = new J0(bArr, 0, 0, false, null);
        try {
            int i10 = j10.f19150a + j10.f19151b;
            j10.f19150a = i10;
            if (i10 <= 0) {
                j10.f19151b = 0;
            } else {
                j10.f19151b = i10;
                j10.f19150a = 0;
            }
        } catch (C2321s1 e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
