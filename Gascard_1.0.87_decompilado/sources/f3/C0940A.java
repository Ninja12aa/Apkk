package f3;

import io.sentry.C1174q;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0940A extends AbstractC0950b {
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, f3.A] */
    public static C0940A b(C0958j c0958j, C1174q c1174q, Integer num) {
        C1668a c1668a = (C1668a) c1174q.f10241H;
        C0958j c0958j2 = C0958j.f7447v;
        if (c0958j != c0958j2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + c0958j + " the value of idRequirement must be non-null");
        }
        if (c0958j == c0958j2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c1668a.f12805a.length == 32) {
            if (c0958j == c0958j2) {
                C1668a.a(new byte[0]);
            } else if (c0958j == C0958j.f7446u) {
                C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
            } else if (c0958j == C0958j.f7445t) {
                C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
            } else {
                throw new IllegalStateException("Unknown Variant: " + c0958j);
            }
            return new Object();
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c1668a.f12805a.length);
    }
}
