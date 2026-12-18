package okio;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class z0 {
    public static final byte[] a(String str) {
        s5.h.f(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.d.f13348b);
        s5.h.e(bytes, "getBytes(...)");
        return bytes;
    }

    public static final ReentrantLock b() {
        return new ReentrantLock();
    }

    public static final String c(byte[] bArr) {
        s5.h.f(bArr, "<this>");
        return new String(bArr, kotlin.text.d.f13348b);
    }
}
