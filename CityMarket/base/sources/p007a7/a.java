package p007a7;

import V6.m;
import java.security.GeneralSecurityException;
import p055d7.v;
import p166k7.b;

/* JADX INFO: compiled from: AesSivKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f10579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f10580d;

    /* JADX INFO: renamed from: a7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesSivKey.java */
    public static class C0146a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f10581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f10582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f10583c;

        private C0146a() {
            this.f10581a = null;
            this.f10582b = null;
            this.f10583c = null;
        }

        public /* synthetic */ C0146a(int i10) {
            this();
        }

        public final a a() throws GeneralSecurityException {
            b bVar;
            p166k7.a aVarB;
            c cVar = this.f10581a;
            if (cVar == null || (bVar = this.f10582b) == null) {
                throw new IllegalArgumentException("Cannot build without parameters and/or key material");
            }
            if (cVar.f10588a != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (cVar.a() && this.f10583c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f10581a.a() && this.f10583c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            c.b bVar2 = this.f10581a.f10589b;
            if (bVar2 == c.b.f10594d) {
                aVarB = v.f26556a;
            } else if (bVar2 == c.b.f10593c) {
                aVarB = v.a(this.f10583c.intValue());
            } else {
                if (bVar2 != c.b.f10592b) {
                    throw new IllegalStateException("Unknown AesSivParameters.Variant: ".concat(String.valueOf(this.f10581a.f10589b)));
                }
                aVarB = v.b(this.f10583c.intValue());
            }
            return new a(this.f10581a, this.f10582b, aVarB, this.f10583c, 0);
        }
    }

    private a(c cVar, b bVar, p166k7.a aVar, Integer num) {
        this.f10577a = cVar;
        this.f10578b = bVar;
        this.f10579c = aVar;
        this.f10580d = num;
    }

    public /* synthetic */ a(c cVar, b bVar, p166k7.a aVar, Integer num, int i10) {
        this(cVar, bVar, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f10580d;
    }

    @Override // p007a7.e, V6.e
    public final m b() {
        return this.f10577a;
    }

    @Override // p007a7.e
    public final p166k7.a c() {
        return this.f10579c;
    }

    @Override // p007a7.e
    /* JADX INFO: renamed from: d */
    public final c b() {
        return this.f10577a;
    }
}
