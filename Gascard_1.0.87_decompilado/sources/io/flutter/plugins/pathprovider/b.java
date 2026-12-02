package io.flutter.plugins.pathprovider;

import g5.C1023q;
import g5.C1024r;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends C1024r {

    /* renamed from: d, reason: collision with root package name */
    public static final b f8350d = new Object();

    @Override // g5.C1024r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        if (b6 != -127) {
            return super.f(b6, byteBuffer);
        }
        Object e5 = e(byteBuffer);
        if (e5 == null) {
            return null;
        }
        return c.values()[((Long) e5).intValue()];
    }

    @Override // g5.C1024r
    public final void k(C1023q c1023q, Object obj) {
        if (obj instanceof c) {
            c1023q.write(129);
            k(c1023q, Integer.valueOf(((c) obj).index));
        } else {
            super.k(c1023q, obj);
        }
    }
}
