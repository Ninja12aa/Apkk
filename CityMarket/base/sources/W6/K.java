package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: XChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f9013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.b f9014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f9015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f9016d;

    private K(M m10, p166k7.b bVar, p166k7.a aVar, Integer num) {
        this.f9013a = m10;
        this.f9014b = bVar;
        this.f9015c = aVar;
        this.f9016d = num;
    }

    public static K e(M.a aVar, p166k7.b bVar, Integer num) throws GeneralSecurityException {
        p166k7.a aVarB;
        M.a aVar2 = M.a.f9024d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException(android.support.v4.media.session.c.k("For given Variant ", String.valueOf(aVar), " the value of idRequirement must be non-null"));
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        p166k7.a aVar3 = bVar.f31070a;
        if (aVar3.f31069a.length != 32) {
            throw new GeneralSecurityException(Dc.a.k(aVar3.f31069a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        M mB = M.b(aVar);
        M.a aVar4 = mB.f9021a;
        if (aVar4 == aVar2) {
            aVarB = p055d7.v.f26556a;
        } else if (aVar4 == M.a.f9023c) {
            aVarB = p055d7.v.a(num.intValue());
        } else {
            if (aVar4 != M.a.f9022b) {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(aVar4)));
            }
            aVarB = p055d7.v.b(num.intValue());
        }
        return new K(mB, bVar, aVarB, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f9016d;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f9013a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f9015c;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f9013a;
    }
}
