package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f5644a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f5645b;

    static {
        Charset.forName("US-ASCII");
        f5644a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f5645b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0627j(bArr, 0, 0, false).e(0);
        } catch (C e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
