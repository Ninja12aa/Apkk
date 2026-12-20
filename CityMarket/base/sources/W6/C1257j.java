package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: W6.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AesEaxKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1257j extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1260m f9065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.b f9066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f9067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f9068d;

    /* JADX INFO: renamed from: W6.j$a */
    /* JADX INFO: compiled from: AesEaxKey.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C1260m f9069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p166k7.b f9070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f9071c;

        private a() {
            this.f9069a = null;
            this.f9070b = null;
            this.f9071c = null;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final C1257j a() throws GeneralSecurityException {
            p166k7.b bVar;
            p166k7.a aVarB;
            C1260m c1260m = this.f9069a;
            if (c1260m == null || (bVar = this.f9070b) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c1260m.f9076a != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (c1260m.a() && this.f9071c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f9069a.a() && this.f9071c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            C1260m.b bVar2 = this.f9069a.f9079d;
            if (bVar2 == C1260m.b.f9086d) {
                aVarB = p055d7.v.f26556a;
            } else if (bVar2 == C1260m.b.f9085c) {
                aVarB = p055d7.v.a(this.f9071c.intValue());
            } else {
                if (bVar2 != C1260m.b.f9084b) {
                    throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.f9069a.f9079d)));
                }
                aVarB = p055d7.v.b(this.f9071c.intValue());
            }
            return new C1257j(this.f9069a, this.f9070b, aVarB, this.f9071c, 0);
        }
    }

    private C1257j(C1260m c1260m, p166k7.b bVar, p166k7.a aVar, Integer num) {
        this.f9065a = c1260m;
        this.f9066b = bVar;
        this.f9067c = aVar;
        this.f9068d = num;
    }

    public /* synthetic */ C1257j(C1260m c1260m, p166k7.b bVar, p166k7.a aVar, Integer num, int i10) {
        this(c1260m, bVar, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f9068d;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f9065a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f9067c;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f9065a;
    }
}
