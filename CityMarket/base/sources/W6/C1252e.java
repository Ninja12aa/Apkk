package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: W6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AesCtrHmacAeadKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1252e extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1256i f9028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.b f9029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.b f9030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p166k7.a f9031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f9032e;

    /* JADX INFO: renamed from: W6.e$a */
    /* JADX INFO: compiled from: AesCtrHmacAeadKey.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C1256i f9033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p166k7.b f9034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p166k7.b f9035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f9036d;

        private a() {
            this.f9033a = null;
            this.f9034b = null;
            this.f9035c = null;
            this.f9036d = null;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final C1252e a() throws GeneralSecurityException {
            p166k7.b bVar;
            p166k7.a aVarB;
            C1256i c1256i = this.f9033a;
            if (c1256i == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            p166k7.b bVar2 = this.f9034b;
            if (bVar2 == null || (bVar = this.f9035c) == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (c1256i.f9043a != bVar2.f31070a.f31069a.length) {
                throw new GeneralSecurityException("AES key size mismatch");
            }
            if (c1256i.f9044b != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("HMAC key size mismatch");
            }
            if (c1256i.a() && this.f9036d == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f9033a.a() && this.f9036d != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            C1256i.c cVar = this.f9033a.f9047e;
            if (cVar == C1256i.c.f9063d) {
                aVarB = p055d7.v.f26556a;
            } else if (cVar == C1256i.c.f9062c) {
                aVarB = p055d7.v.a(this.f9036d.intValue());
            } else {
                if (cVar != C1256i.c.f9061b) {
                    throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.f9033a.f9047e)));
                }
                aVarB = p055d7.v.b(this.f9036d.intValue());
            }
            return new C1252e(this.f9033a, this.f9034b, this.f9035c, aVarB, this.f9036d, 0);
        }
    }

    private C1252e(C1256i c1256i, p166k7.b bVar, p166k7.b bVar2, p166k7.a aVar, Integer num) {
        this.f9028a = c1256i;
        this.f9029b = bVar;
        this.f9030c = bVar2;
        this.f9031d = aVar;
        this.f9032e = num;
    }

    public /* synthetic */ C1252e(C1256i c1256i, p166k7.b bVar, p166k7.b bVar2, p166k7.a aVar, Integer num, int i10) {
        this(c1256i, bVar, bVar2, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f9032e;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f9028a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f9031d;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f9028a;
    }
}
