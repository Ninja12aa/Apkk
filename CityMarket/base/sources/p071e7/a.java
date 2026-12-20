package p071e7;

import V6.m;
import java.security.GeneralSecurityException;
import p055d7.v;
import p166k7.b;

/* JADX INFO: compiled from: AesCmacKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f26753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f26754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p166k7.a f26755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f26756d;

    /* JADX INFO: renamed from: e7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCmacKey.java */
    public static class C0319a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f26757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f26758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f26759c;

        private C0319a() {
            this.f26757a = null;
            this.f26758b = null;
            this.f26759c = null;
        }

        public /* synthetic */ C0319a(int i10) {
            this();
        }

        public final a a() throws GeneralSecurityException {
            b bVar;
            p166k7.a aVarA;
            c cVar = this.f26757a;
            if (cVar == null || (bVar = this.f26758b) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (cVar.f26764a != bVar.f31070a.f31069a.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (cVar.a() && this.f26759c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f26757a.a() && this.f26759c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            c.b bVar2 = this.f26757a.f26766c;
            if (bVar2 == c.b.f26773e) {
                aVarA = v.f26556a;
            } else if (bVar2 == c.b.f26772d || bVar2 == c.b.f26771c) {
                aVarA = v.a(this.f26759c.intValue());
            } else {
                if (bVar2 != c.b.f26770b) {
                    throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.f26757a.f26766c)));
                }
                aVarA = v.b(this.f26759c.intValue());
            }
            return new a(this.f26757a, this.f26758b, aVarA, this.f26759c, 0);
        }
    }

    private a(c cVar, b bVar, p166k7.a aVar, Integer num) {
        this.f26753a = cVar;
        this.f26754b = bVar;
        this.f26755c = aVar;
        this.f26756d = num;
    }

    public /* synthetic */ a(c cVar, b bVar, p166k7.a aVar, Integer num, int i10) {
        this(cVar, bVar, aVar, num);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f26756d;
    }

    @Override // p071e7.j, V6.e
    public final m b() {
        return this.f26753a;
    }

    @Override // p071e7.j
    public final p166k7.a c() {
        return this.f26755c;
    }

    @Override // p071e7.j
    /* JADX INFO: renamed from: d */
    public final k b() {
        return this.f26753a;
    }
}
