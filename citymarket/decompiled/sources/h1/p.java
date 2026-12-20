package h1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: s, reason: collision with root package name */
    private static final String f28357s = androidx.work.l.f("WorkSpec");

    /* renamed from: t, reason: collision with root package name */
    public static final m.a f28358t = new a();

    /* renamed from: a, reason: collision with root package name */
    public String f28359a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.work.u f28360b;

    /* renamed from: c, reason: collision with root package name */
    public String f28361c;

    /* renamed from: d, reason: collision with root package name */
    public String f28362d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.work.e f28363e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.work.e f28364f;

    /* renamed from: g, reason: collision with root package name */
    public long f28365g;

    /* renamed from: h, reason: collision with root package name */
    public long f28366h;

    /* renamed from: i, reason: collision with root package name */
    public long f28367i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.work.c f28368j;

    /* renamed from: k, reason: collision with root package name */
    public int f28369k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.work.a f28370l;

    /* renamed from: m, reason: collision with root package name */
    public long f28371m;

    /* renamed from: n, reason: collision with root package name */
    public long f28372n;

    /* renamed from: o, reason: collision with root package name */
    public long f28373o;

    /* renamed from: p, reason: collision with root package name */
    public long f28374p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f28375q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.work.p f28376r;

    class a implements m.a {
        a() {
        }

        @Override // m.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List apply(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public String f28377a;

        /* renamed from: b, reason: collision with root package name */
        public androidx.work.u f28378b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f28378b != bVar.f28378b) {
                return false;
            }
            return this.f28377a.equals(bVar.f28377a);
        }

        public int hashCode() {
            return (this.f28377a.hashCode() * 31) + this.f28378b.hashCode();
        }
    }

    public p(p pVar) {
        this.f28360b = androidx.work.u.ENQUEUED;
        androidx.work.e eVar = androidx.work.e.f5027c;
        this.f28363e = eVar;
        this.f28364f = eVar;
        this.f28368j = androidx.work.c.f5006i;
        this.f28370l = androidx.work.a.EXPONENTIAL;
        this.f28371m = 30000L;
        this.f28374p = -1L;
        this.f28376r = androidx.work.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f28359a = pVar.f28359a;
        this.f28361c = pVar.f28361c;
        this.f28360b = pVar.f28360b;
        this.f28362d = pVar.f28362d;
        this.f28363e = new androidx.work.e(pVar.f28363e);
        this.f28364f = new androidx.work.e(pVar.f28364f);
        this.f28365g = pVar.f28365g;
        this.f28366h = pVar.f28366h;
        this.f28367i = pVar.f28367i;
        this.f28368j = new androidx.work.c(pVar.f28368j);
        this.f28369k = pVar.f28369k;
        this.f28370l = pVar.f28370l;
        this.f28371m = pVar.f28371m;
        this.f28372n = pVar.f28372n;
        this.f28373o = pVar.f28373o;
        this.f28374p = pVar.f28374p;
        this.f28375q = pVar.f28375q;
        this.f28376r = pVar.f28376r;
    }

    public long a() {
        if (c()) {
            return this.f28372n + Math.min(18000000L, this.f28370l == androidx.work.a.LINEAR ? this.f28371m * this.f28369k : (long) Math.scalb(this.f28371m, this.f28369k - 1));
        }
        if (!d()) {
            long j10 = this.f28372n;
            if (j10 == 0) {
                j10 = System.currentTimeMillis();
            }
            return j10 + this.f28365g;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j11 = this.f28372n;
        long j12 = j11 == 0 ? currentTimeMillis + this.f28365g : j11;
        long j13 = this.f28367i;
        long j14 = this.f28366h;
        if (j13 != j14) {
            return j12 + j14 + (j11 == 0 ? j13 * (-1) : 0L);
        }
        return j12 + (j11 != 0 ? j14 : 0L);
    }

    public boolean b() {
        return !androidx.work.c.f5006i.equals(this.f28368j);
    }

    public boolean c() {
        return this.f28360b == androidx.work.u.ENQUEUED && this.f28369k > 0;
    }

    public boolean d() {
        return this.f28366h != 0;
    }

    public void e(long j10) {
        if (j10 > 18000000) {
            androidx.work.l.c().h(f28357s, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            j10 = 18000000;
        }
        if (j10 < 10000) {
            androidx.work.l.c().h(f28357s, "Backoff delay duration less than minimum value", new Throwable[0]);
            j10 = 10000;
        }
        this.f28371m = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f28365g != pVar.f28365g || this.f28366h != pVar.f28366h || this.f28367i != pVar.f28367i || this.f28369k != pVar.f28369k || this.f28371m != pVar.f28371m || this.f28372n != pVar.f28372n || this.f28373o != pVar.f28373o || this.f28374p != pVar.f28374p || this.f28375q != pVar.f28375q || !this.f28359a.equals(pVar.f28359a) || this.f28360b != pVar.f28360b || !this.f28361c.equals(pVar.f28361c)) {
            return false;
        }
        String str = this.f28362d;
        if (str == null ? pVar.f28362d == null : str.equals(pVar.f28362d)) {
            return this.f28363e.equals(pVar.f28363e) && this.f28364f.equals(pVar.f28364f) && this.f28368j.equals(pVar.f28368j) && this.f28370l == pVar.f28370l && this.f28376r == pVar.f28376r;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.f28359a.hashCode() * 31) + this.f28360b.hashCode()) * 31) + this.f28361c.hashCode()) * 31;
        String str = this.f28362d;
        int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f28363e.hashCode()) * 31) + this.f28364f.hashCode()) * 31;
        long j10 = this.f28365g;
        int i10 = (hashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f28366h;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f28367i;
        int hashCode3 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f28368j.hashCode()) * 31) + this.f28369k) * 31) + this.f28370l.hashCode()) * 31;
        long j13 = this.f28371m;
        int i12 = (hashCode3 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f28372n;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f28373o;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f28374p;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f28375q ? 1 : 0)) * 31) + this.f28376r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f28359a + "}";
    }

    public p(String str, String str2) {
        this.f28360b = androidx.work.u.ENQUEUED;
        androidx.work.e eVar = androidx.work.e.f5027c;
        this.f28363e = eVar;
        this.f28364f = eVar;
        this.f28368j = androidx.work.c.f5006i;
        this.f28370l = androidx.work.a.EXPONENTIAL;
        this.f28371m = 30000L;
        this.f28374p = -1L;
        this.f28376r = androidx.work.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f28359a = str;
        this.f28361c = str2;
    }
}
