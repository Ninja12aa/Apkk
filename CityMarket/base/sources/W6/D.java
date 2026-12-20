package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyKmsEnvelopeAeadKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f8967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.a f8968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f8969c;

    private D(E e10, p166k7.a aVar, Integer num) {
        this.f8967a = e10;
        this.f8968b = aVar;
        this.f8969c = num;
    }

    public static D e(E e10, Integer num) throws GeneralSecurityException {
        p166k7.a aVarB;
        E.c cVar = e10.f8970a;
        if (cVar == E.c.f8986c) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarB = p055d7.v.f26556a;
        } else {
            if (cVar != E.c.f8985b) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(e10.f8970a)));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarB = p055d7.v.b(num.intValue());
        }
        return new D(e10, aVarB, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f8969c;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f8967a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f8968b;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f8967a;
    }
}
