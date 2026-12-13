package o7;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* renamed from: o7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1046b extends w {

    /* renamed from: d, reason: collision with root package name */
    public static final C1046b f14710d = new C1046b();

    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        if (b9 != -127) {
            return super.f(b9, byteBuffer);
        }
        Object e9 = e(byteBuffer);
        if (e9 == null) {
            return null;
        }
        return EnumC1047c.values()[((Long) e9).intValue()];
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (!(obj instanceof EnumC1047c)) {
            super.k(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(129);
            k(byteArrayOutputStream, obj == null ? null : Integer.valueOf(((EnumC1047c) obj).f14712a));
        }
    }
}
