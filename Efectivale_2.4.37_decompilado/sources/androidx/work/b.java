package androidx.work;

import android.os.Build;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: i, reason: collision with root package name */
    public static final b f4952i = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private j f4953a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f4954b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4955c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4956d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4957e;

    /* renamed from: f, reason: collision with root package name */
    private long f4958f;

    /* renamed from: g, reason: collision with root package name */
    private long f4959g;

    /* renamed from: h, reason: collision with root package name */
    private c f4960h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f4961a = false;

        /* renamed from: b, reason: collision with root package name */
        boolean f4962b = false;

        /* renamed from: c, reason: collision with root package name */
        j f4963c = j.NOT_REQUIRED;

        /* renamed from: d, reason: collision with root package name */
        boolean f4964d = false;

        /* renamed from: e, reason: collision with root package name */
        boolean f4965e = false;

        /* renamed from: f, reason: collision with root package name */
        long f4966f = -1;

        /* renamed from: g, reason: collision with root package name */
        long f4967g = -1;

        /* renamed from: h, reason: collision with root package name */
        c f4968h = new c();

        public b a() {
            return new b(this);
        }

        public a b(j jVar) {
            this.f4963c = jVar;
            return this;
        }
    }

    public b() {
        this.f4953a = j.NOT_REQUIRED;
        this.f4958f = -1L;
        this.f4959g = -1L;
        this.f4960h = new c();
    }

    public c a() {
        return this.f4960h;
    }

    public j b() {
        return this.f4953a;
    }

    public long c() {
        return this.f4958f;
    }

    public long d() {
        return this.f4959g;
    }

    public boolean e() {
        if (this.f4960h.c() > 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f4954b != bVar.f4954b || this.f4955c != bVar.f4955c || this.f4956d != bVar.f4956d || this.f4957e != bVar.f4957e || this.f4958f != bVar.f4958f || this.f4959g != bVar.f4959g || this.f4953a != bVar.f4953a) {
            return false;
        }
        return this.f4960h.equals(bVar.f4960h);
    }

    public boolean f() {
        return this.f4956d;
    }

    public boolean g() {
        return this.f4954b;
    }

    public boolean h() {
        return this.f4955c;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f4953a.hashCode() * 31) + (this.f4954b ? 1 : 0)) * 31) + (this.f4955c ? 1 : 0)) * 31) + (this.f4956d ? 1 : 0)) * 31) + (this.f4957e ? 1 : 0)) * 31;
        long j6 = this.f4958f;
        int i6 = (hashCode + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f4959g;
        return ((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f4960h.hashCode();
    }

    public boolean i() {
        return this.f4957e;
    }

    public void j(c cVar) {
        this.f4960h = cVar;
    }

    public void k(j jVar) {
        this.f4953a = jVar;
    }

    public void l(boolean z6) {
        this.f4956d = z6;
    }

    public void m(boolean z6) {
        this.f4954b = z6;
    }

    public void n(boolean z6) {
        this.f4955c = z6;
    }

    public void o(boolean z6) {
        this.f4957e = z6;
    }

    public void p(long j6) {
        this.f4958f = j6;
    }

    public void q(long j6) {
        this.f4959g = j6;
    }

    b(a aVar) {
        this.f4953a = j.NOT_REQUIRED;
        this.f4958f = -1L;
        this.f4959g = -1L;
        this.f4960h = new c();
        this.f4954b = aVar.f4961a;
        int i6 = Build.VERSION.SDK_INT;
        this.f4955c = aVar.f4962b;
        this.f4953a = aVar.f4963c;
        this.f4956d = aVar.f4964d;
        this.f4957e = aVar.f4965e;
        if (i6 >= 24) {
            this.f4960h = aVar.f4968h;
            this.f4958f = aVar.f4966f;
            this.f4959g = aVar.f4967g;
        }
    }

    public b(b bVar) {
        this.f4953a = j.NOT_REQUIRED;
        this.f4958f = -1L;
        this.f4959g = -1L;
        this.f4960h = new c();
        this.f4954b = bVar.f4954b;
        this.f4955c = bVar.f4955c;
        this.f4953a = bVar.f4953a;
        this.f4956d = bVar.f4956d;
        this.f4957e = bVar.f4957e;
        this.f4960h = bVar.f4960h;
    }
}
