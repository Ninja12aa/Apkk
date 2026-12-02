package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0687j;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f6965a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f6966b;

    static {
        Charset.forName("US-ASCII");
        f6965a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f6966b = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC0687j.h(bArr, 0, 0, false);
    }

    public static void a(String str, Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
