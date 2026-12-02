package okio;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class z0 {
    public static final byte[] a(String str) {
        s5.h.f(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.d.f13351b);
        s5.h.e(bytes, "getBytes(...)");
        return bytes;
    }

    public static final ReentrantLock b() {
        return new ReentrantLock();
    }

    public static final String c(byte[] bArr) {
        s5.h.f(bArr, "<this>");
        return new String(bArr, kotlin.text.d.f13351b);
    }
}
