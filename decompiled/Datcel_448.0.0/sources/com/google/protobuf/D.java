package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f11274a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f11275b;

    static {
        Charset.forName("US-ASCII");
        f11274a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f11275b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw F.b();
            }
            int i9 = (0 - 0) + length;
            if (i9 < 0) {
                throw F.c();
            }
            if (i9 > Integer.MAX_VALUE) {
                throw F.d();
            }
        } catch (F e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static int a(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }
}
