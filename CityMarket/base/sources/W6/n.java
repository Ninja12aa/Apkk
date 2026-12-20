package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesGcmKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC1249b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f9088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p166k7.b f9089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f9090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f9091d;

    /* JADX INFO: compiled from: AesGcmKey.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f9092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p166k7.b f9093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f9094c;

        private a() {
            this.f9092a = null;
            this.f9093b = null;
            this.f9094c = null;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final n a() throws GeneralSecurityException {
            p166k7.b bVar;
            p166k7.a aVarB;
            q qVar = this.f9092a;
            if (qVar == null || (bVar = this.f9093b) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (qVar.f9101a != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (qVar.a() && this.f9094c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f9092a.a() && this.f9094c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            q.b bVar2 = this.f9092a.f9104d;
            if (bVar2 == q.b.f9111d) {
                aVarB = p055d7.v.f26556a;
            } else if (bVar2 == q.b.f9110c) {
                aVarB = p055d7.v.a(this.f9094c.intValue());
            } else {
                if (bVar2 != q.b.f9109b) {
                    throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.f9092a.f9104d)));
                }
                aVarB = p055d7.v.b(this.f9094c.intValue());
            }
            return new n(this.f9092a, this.f9093b, aVarB, this.f9094c, 0);
        }
    }

    private n(q qVar, p166k7.b bVar, p166k7.a aVar, Integer num) {
        this.f9088a = qVar;
        this.f9089b = bVar;
        this.f9090c = aVar;
        this.f9091d = num;
    }

    public /* synthetic */ n(q qVar, p166k7.b bVar, p166k7.a aVar, Integer num, int i10) {
        this(qVar, bVar, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f9091d;
    }

    @Override // W6.AbstractC1249b, V6.e
    public final V6.m b() {
        return this.f9088a;
    }

    @Override // W6.AbstractC1249b
    public final p166k7.a c() {
        return this.f9090c;
    }

    @Override // W6.AbstractC1249b
    /* JADX INFO: renamed from: d */
    public final AbstractC1250c b() {
        return this.f9088a;
    }
}
