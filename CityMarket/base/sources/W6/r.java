package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesGcmSivKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f9113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.b f9114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f9115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f9116d;

    /* JADX INFO: compiled from: AesGcmSivKey.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t f9117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p166k7.b f9118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f9119c;

        private a() {
            this.f9117a = null;
            this.f9118b = null;
            this.f9119c = null;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final r a() throws GeneralSecurityException {
            p166k7.b bVar;
            p166k7.a aVarB;
            t tVar = this.f9117a;
            if (tVar == null || (bVar = this.f9118b) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (tVar.f9124a != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (tVar.a() && this.f9119c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f9117a.a() && this.f9119c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            t.b bVar2 = this.f9117a.f9125b;
            if (bVar2 == t.b.f9130d) {
                aVarB = p055d7.v.f26556a;
            } else if (bVar2 == t.b.f9129c) {
                aVarB = p055d7.v.a(this.f9119c.intValue());
            } else {
                if (bVar2 != t.b.f9128b) {
                    throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.f9117a.f9125b)));
                }
                aVarB = p055d7.v.b(this.f9119c.intValue());
            }
            return new r(this.f9117a, this.f9118b, aVarB, this.f9119c, 0);
        }
    }

    private r(t tVar, p166k7.b bVar, p166k7.a aVar, Integer num) {
        this.f9113a = tVar;
        this.f9114b = bVar;
        this.f9115c = aVar;
        this.f9116d = num;
    }

    public /* synthetic */ r(t tVar, p166k7.b bVar, p166k7.a aVar, Integer num, int i10) {
        this(tVar, bVar, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f9116d;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f9113a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f9115c;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f9113a;
    }
}
