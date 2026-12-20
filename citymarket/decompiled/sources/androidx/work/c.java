package androidx.work;

import android.os.Build;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: i, reason: collision with root package name */
    public static final c f5006i = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private m f5007a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5008b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5009c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5010d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5011e;

    /* renamed from: f, reason: collision with root package name */
    private long f5012f;

    /* renamed from: g, reason: collision with root package name */
    private long f5013g;

    /* renamed from: h, reason: collision with root package name */
    private d f5014h;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f5015a = false;

        /* renamed from: b, reason: collision with root package name */
        boolean f5016b = false;

        /* renamed from: c, reason: collision with root package name */
        m f5017c = m.NOT_REQUIRED;

        /* renamed from: d, reason: collision with root package name */
        boolean f5018d = false;

        /* renamed from: e, reason: collision with root package name */
        boolean f5019e = false;

        /* renamed from: f, reason: collision with root package name */
        long f5020f = -1;

        /* renamed from: g, reason: collision with root package name */
        long f5021g = -1;

        /* renamed from: h, reason: collision with root package name */
        d f5022h = new d();

        public c a() {
            return new c(this);
        }

        public a b(m mVar) {
            this.f5017c = mVar;
            return this;
        }
    }

    public c() {
        this.f5007a = m.NOT_REQUIRED;
        this.f5012f = -1L;
        this.f5013g = -1L;
        this.f5014h = new d();
    }

    public d a() {
        return this.f5014h;
    }

    public m b() {
        return this.f5007a;
    }

    public long c() {
        return this.f5012f;
    }

    public long d() {
        return this.f5013g;
    }

    public boolean e() {
        return this.f5014h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f5008b == cVar.f5008b && this.f5009c == cVar.f5009c && this.f5010d == cVar.f5010d && this.f5011e == cVar.f5011e && this.f5012f == cVar.f5012f && this.f5013g == cVar.f5013g && this.f5007a == cVar.f5007a) {
            return this.f5014h.equals(cVar.f5014h);
        }
        return false;
    }

    public boolean f() {
        return this.f5010d;
    }

    public boolean g() {
        return this.f5008b;
    }

    public boolean h() {
        return this.f5009c;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f5007a.hashCode() * 31) + (this.f5008b ? 1 : 0)) * 31) + (this.f5009c ? 1 : 0)) * 31) + (this.f5010d ? 1 : 0)) * 31) + (this.f5011e ? 1 : 0)) * 31;
        long j10 = this.f5012f;
        int i10 = (hashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f5013g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f5014h.hashCode();
    }

    public boolean i() {
        return this.f5011e;
    }

    public void j(d dVar) {
        this.f5014h = dVar;
    }

    public void k(m mVar) {
        this.f5007a = mVar;
    }

    public void l(boolean z10) {
        this.f5010d = z10;
    }

    public void m(boolean z10) {
        this.f5008b = z10;
    }

    public void n(boolean z10) {
        this.f5009c = z10;
    }

    public void o(boolean z10) {
        this.f5011e = z10;
    }

    public void p(long j10) {
        this.f5012f = j10;
    }

    public void q(long j10) {
        this.f5013g = j10;
    }

    c(a aVar) {
        this.f5007a = m.NOT_REQUIRED;
        this.f5012f = -1L;
        this.f5013g = -1L;
        this.f5014h = new d();
        this.f5008b = aVar.f5015a;
        int i10 = Build.VERSION.SDK_INT;
        this.f5009c = i10 >= 23 && aVar.f5016b;
        this.f5007a = aVar.f5017c;
        this.f5010d = aVar.f5018d;
        this.f5011e = aVar.f5019e;
        if (i10 >= 24) {
            this.f5014h = aVar.f5022h;
            this.f5012f = aVar.f5020f;
            this.f5013g = aVar.f5021g;
        }
    }

    public c(c cVar) {
        this.f5007a = m.NOT_REQUIRED;
        this.f5012f = -1L;
        this.f5013g = -1L;
        this.f5014h = new d();
        this.f5008b = cVar.f5008b;
        this.f5009c = cVar.f5009c;
        this.f5007a = cVar.f5007a;
        this.f5010d = cVar.f5010d;
        this.f5011e = cVar.f5011e;
        this.f5014h = cVar.f5014h;
    }
}
