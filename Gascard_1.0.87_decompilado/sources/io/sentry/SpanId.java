package io.sentry;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SpanId implements T {

    /* renamed from: L, reason: collision with root package name */
    public static final SpanId f8727L = new SpanId("00000000-0000-0000-0000-000000000000".replace("-", "").substring(0, 16));

    /* renamed from: H, reason: collision with root package name */
    public volatile String f8728H;

    public SpanId(String str) {
        Objects.requireNonNull(str, "value is required");
        this.f8728H = str;
    }

    public final String a() {
        String str;
        String str2 = this.f8728H;
        if (str2 == null) {
            synchronized (this) {
                try {
                    str = this.f8728H;
                    if (str == null) {
                        byte[] bArr = new byte[8];
                        io.sentry.util.n.a().b(bArr);
                        byte b6 = (byte) (bArr[6] & 15);
                        bArr[6] = b6;
                        bArr[6] = (byte) (b6 | 64);
                        long j = 0;
                        for (int i6 = 0; i6 < 8; i6++) {
                            j = (j << 8) | (bArr[i6] & 255);
                        }
                        char[] cArr = new char[16];
                        io.sentry.util.s.a(cArr, j);
                        String str3 = new String(cArr);
                        this.f8728H = str3;
                        str = str3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }
        return str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SpanId.class == obj.getClass()) {
            return a().equals(((SpanId) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.q(a());
    }

    public final String toString() {
        return a();
    }
}
