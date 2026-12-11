package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class F5 {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f7706a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f7707b;

    static {
        Charset.forName("US-ASCII");
        f7706a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f7707b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
