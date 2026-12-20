package p071e7;

import V6.m;
import java.security.GeneralSecurityException;
import p055d7.v;
import p166k7.b;

/* JADX INFO: compiled from: HmacKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f26777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f26778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f26779d;

    /* JADX INFO: compiled from: HmacKey.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f26780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f26781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f26782c;

        private a() {
            this.f26780a = null;
            this.f26781b = null;
            this.f26782c = null;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final f a() throws GeneralSecurityException {
            b bVar;
            p166k7.a aVarA;
            h hVar = this.f26780a;
            if (hVar == null || (bVar = this.f26781b) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (hVar.f26789a != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (hVar.a() && this.f26782c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f26780a.a() && this.f26782c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            h.c cVar = this.f26780a.f26791c;
            if (cVar == h.c.f26806e) {
                aVarA = v.f26556a;
            } else if (cVar == h.c.f26805d || cVar == h.c.f26804c) {
                aVarA = v.a(this.f26782c.intValue());
            } else {
                if (cVar != h.c.f26803b) {
                    throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.f26780a.f26791c)));
                }
                aVarA = v.b(this.f26782c.intValue());
            }
            return new f(this.f26780a, this.f26781b, aVarA, this.f26782c, 0);
        }
    }

    private f(h hVar, b bVar, p166k7.a aVar, Integer num) {
        this.f26776a = hVar;
        this.f26777b = bVar;
        this.f26778c = aVar;
        this.f26779d = num;
    }

    public /* synthetic */ f(h hVar, b bVar, p166k7.a aVar, Integer num, int i10) {
        this(hVar, bVar, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f26779d;
    }

    @Override // p071e7.j, V6.e
    public final m b() {
        return this.f26776a;
    }

    @Override // p071e7.j
    public final p166k7.a c() {
        return this.f26778c;
    }

    @Override // p071e7.j
    /* JADX INFO: renamed from: d */
    public final k b() {
        return this.f26776a;
    }
}
