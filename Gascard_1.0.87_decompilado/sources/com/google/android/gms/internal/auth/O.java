package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class O {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f6573a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f6574b;

    static {
        Charset.forName("US-ASCII");
        f6573a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f6574b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
