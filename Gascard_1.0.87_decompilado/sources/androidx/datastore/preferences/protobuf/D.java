package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f5836a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f5837b;

    static {
        Charset.forName("US-ASCII");
        f5836a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f5837b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0685h(bArr, 0, 0, false).l(0);
        } catch (E e5) {
            throw new IllegalArgumentException(e5);
        }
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
