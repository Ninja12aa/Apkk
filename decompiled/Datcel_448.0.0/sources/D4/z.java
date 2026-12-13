package D4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class z extends AbstractC0034b {
    public static z b(j jVar, D0.n nVar, Integer num) {
        j jVar2 = j.f1470y;
        if (jVar != jVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + jVar + " the value of idRequirement must be non-null");
        }
        if (jVar == jVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        P4.a aVar = (P4.a) nVar.f1314b;
        if (aVar.f5316a.length != 32) {
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + aVar.f5316a.length);
        }
        if (jVar == jVar2) {
            P4.a.a(new byte[0]);
        } else if (jVar == j.f1469x) {
            P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        } else {
            if (jVar != j.f1468w) {
                throw new IllegalStateException("Unknown Variant: " + jVar);
            }
            P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        return new z();
    }
}
