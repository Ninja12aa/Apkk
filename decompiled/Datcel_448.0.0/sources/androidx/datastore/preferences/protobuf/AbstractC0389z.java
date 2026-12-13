package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0389z {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f9030a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f9031b;

    static {
        Charset.forName("US-ASCII");
        f9030a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f9031b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0374j(bArr, 0, 0, false).l(0);
        } catch (B e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }
}
