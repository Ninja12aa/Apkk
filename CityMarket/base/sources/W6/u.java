package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes.dex */
public final class u extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f9132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.b f9133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f9134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f9135d;

    private u(w wVar, p166k7.b bVar, p166k7.a aVar, Integer num) {
        this.f9132a = wVar;
        this.f9133b = bVar;
        this.f9134c = aVar;
        this.f9135d = num;
    }

    public static u e(w.a aVar, p166k7.b bVar, Integer num) throws GeneralSecurityException {
        p166k7.a aVarB;
        w.a aVar2 = w.a.f9142d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException(android.support.v4.media.session.c.k("For given Variant ", String.valueOf(aVar), " the value of idRequirement must be non-null"));
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        p166k7.a aVar3 = bVar.f31070a;
        if (aVar3.f31069a.length != 32) {
            throw new GeneralSecurityException(Dc.a.k(aVar3.f31069a.length, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        w wVarB = w.b(aVar);
        w.a aVar4 = wVarB.f9139a;
        if (aVar4 == aVar2) {
            aVarB = p055d7.v.f26556a;
        } else if (aVar4 == w.a.f9141c) {
            aVarB = p055d7.v.a(num.intValue());
        } else {
            if (aVar4 != w.a.f9140b) {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(aVar4)));
            }
            aVarB = p055d7.v.b(num.intValue());
        }
        return new u(wVarB, bVar, aVarB, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f9135d;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f9132a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f9134c;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f9132a;
    }
}
