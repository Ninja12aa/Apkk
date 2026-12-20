package hc;

/* loaded from: classes3.dex */
public class h implements kc.j {

    /* renamed from: a, reason: collision with root package name */
    protected je.g f28762a;

    static class a implements ic.h {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28763a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f28764b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28765c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f28766d;

        a(String str, String str2, int i10, int i11) {
            this.f28763a = str;
            this.f28764b = str2;
            this.f28765c = i10;
            this.f28766d = i11;
        }

        @Override // ic.h
        public String a() {
            return this.f28763a;
        }

        @Override // ic.h
        public int b() {
            return this.f28765c;
        }

        @Override // ic.h
        public String c() {
            return null;
        }

        @Override // ic.h
        public String d() {
            return null;
        }

        @Override // ic.h
        public String e() {
            return this.f28764b;
        }

        @Override // ic.h
        public int f() {
            return this.f28766d;
        }

        @Override // ic.h
        public int g() {
            return -1;
        }

        @Override // ic.h
        public String h() {
            return null;
        }
    }

    public h(je.g gVar) {
        g(gVar);
    }

    protected static je.m a(kc.l lVar) {
        return new je.m(lVar.getMessage(), lVar.e(), lVar.c(), lVar.d(), lVar.b(), lVar.a());
    }

    protected static kc.l c(je.m mVar) {
        return new kc.l(new a(mVar.d(), mVar.e(), mVar.b(), mVar.c()), mVar.getMessage(), mVar);
    }

    protected static ic.k d(je.j jVar) {
        return new ic.k(jVar.getMessage(), jVar);
    }

    @Override // kc.j
    public void b(String str, String str2, kc.l lVar) {
        if (this.f28762a != null) {
            try {
                this.f28762a.j(a(lVar));
            } catch (je.m e10) {
                throw c(e10);
            } catch (je.j e11) {
                throw d(e11);
            }
        }
    }

    public je.g e() {
        return this.f28762a;
    }

    @Override // kc.j
    public void f(String str, String str2, kc.l lVar) {
        if (this.f28762a != null) {
            try {
                this.f28762a.A(a(lVar));
            } catch (je.m e10) {
                throw c(e10);
            } catch (je.j e11) {
                throw d(e11);
            }
        }
    }

    public void g(je.g gVar) {
        this.f28762a = gVar;
    }

    @Override // kc.j
    public void h(String str, String str2, kc.l lVar) {
        if (this.f28762a != null) {
            try {
                this.f28762a.g(a(lVar));
            } catch (je.m e10) {
                throw c(e10);
            } catch (je.j e11) {
                throw d(e11);
            }
        }
    }
}
