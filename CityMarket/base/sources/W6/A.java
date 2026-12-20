package W6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyKmsAeadKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f8955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.a f8956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f8957c;

    private A(B b10, p166k7.a aVar, Integer num) {
        this.f8955a = b10;
        this.f8956b = aVar;
        this.f8957c = num;
    }

    public static A e(B b10, Integer num) throws GeneralSecurityException {
        p166k7.a aVarB;
        B.a aVar = b10.f8959b;
        if (aVar == B.a.f8960b) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarB = p166k7.a.b(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (aVar != B.a.f8961c) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(b10.f8959b)));
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarB = p166k7.a.b(new byte[0]);
        }
        return new A(b10, aVarB, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f8957c;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f8955a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f8956b;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f8955a;
    }
}
