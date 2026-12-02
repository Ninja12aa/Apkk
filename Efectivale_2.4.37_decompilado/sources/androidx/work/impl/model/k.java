package androidx.work.impl.model;

import androidx.arch.core.util.Function;
import androidx.work.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: s, reason: collision with root package name */
    private static final String f5168s = androidx.work.i.f("WorkSpec");

    /* renamed from: t, reason: collision with root package name */
    public static final Function f5169t = new a();

    /* renamed from: a, reason: collision with root package name */
    public String f5170a;

    /* renamed from: b, reason: collision with root package name */
    public o f5171b;

    /* renamed from: c, reason: collision with root package name */
    public String f5172c;

    /* renamed from: d, reason: collision with root package name */
    public String f5173d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.work.d f5174e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.work.d f5175f;

    /* renamed from: g, reason: collision with root package name */
    public long f5176g;

    /* renamed from: h, reason: collision with root package name */
    public long f5177h;

    /* renamed from: i, reason: collision with root package name */
    public long f5178i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.work.b f5179j;

    /* renamed from: k, reason: collision with root package name */
    public int f5180k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.work.a f5181l;

    /* renamed from: m, reason: collision with root package name */
    public long f5182m;

    /* renamed from: n, reason: collision with root package name */
    public long f5183n;

    /* renamed from: o, reason: collision with root package name */
    public long f5184o;

    /* renamed from: p, reason: collision with root package name */
    public long f5185p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5186q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.work.l f5187r;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Function {
        a() {
        }

        @Override // androidx.arch.core.util.Function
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
            android.support.v4.media.session.a.a(it.next());
            throw null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public String f5188a;

        /* renamed from: b, reason: collision with root package name */
        public o f5189b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f5189b != bVar.f5189b) {
                return false;
            }
            return this.f5188a.equals(bVar.f5188a);
        }

        public int hashCode() {
            return (this.f5188a.hashCode() * 31) + this.f5189b.hashCode();
        }
    }

    public k(String str, String str2) {
        this.f5171b = o.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.f4973c;
        this.f5174e = dVar;
        this.f5175f = dVar;
        this.f5179j = androidx.work.b.f4952i;
        this.f5181l = androidx.work.a.EXPONENTIAL;
        this.f5182m = 30000L;
        this.f5185p = -1L;
        this.f5187r = androidx.work.l.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f5170a = str;
        this.f5172c = str2;
    }

    public long a() {
        long j6;
        long scalb;
        if (c()) {
            if (this.f5181l == androidx.work.a.LINEAR) {
                scalb = this.f5182m * this.f5180k;
            } else {
                scalb = Math.scalb((float) this.f5182m, this.f5180k - 1);
            }
            return this.f5183n + Math.min(18000000L, scalb);
        }
        long j7 = 0;
        if (d()) {
            long currentTimeMillis = System.currentTimeMillis();
            long j8 = this.f5183n;
            if (j8 == 0) {
                j6 = currentTimeMillis + this.f5176g;
            } else {
                j6 = j8;
            }
            long j9 = this.f5178i;
            long j10 = this.f5177h;
            if (j9 != j10) {
                if (j8 == 0) {
                    j7 = j9 * (-1);
                }
                return j6 + j10 + j7;
            }
            if (j8 != 0) {
                j7 = j10;
            }
            return j6 + j7;
        }
        long j11 = this.f5183n;
        if (j11 == 0) {
            j11 = System.currentTimeMillis();
        }
        return j11 + this.f5176g;
    }

    public boolean b() {
        return !androidx.work.b.f4952i.equals(this.f5179j);
    }

    public boolean c() {
        if (this.f5171b == o.ENQUEUED && this.f5180k > 0) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f5177h != 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f5176g != kVar.f5176g || this.f5177h != kVar.f5177h || this.f5178i != kVar.f5178i || this.f5180k != kVar.f5180k || this.f5182m != kVar.f5182m || this.f5183n != kVar.f5183n || this.f5184o != kVar.f5184o || this.f5185p != kVar.f5185p || this.f5186q != kVar.f5186q || !this.f5170a.equals(kVar.f5170a) || this.f5171b != kVar.f5171b || !this.f5172c.equals(kVar.f5172c)) {
                return false;
            }
            String str = this.f5173d;
            if (str == null ? kVar.f5173d != null : !str.equals(kVar.f5173d)) {
                return false;
            }
            if (this.f5174e.equals(kVar.f5174e) && this.f5175f.equals(kVar.f5175f) && this.f5179j.equals(kVar.f5179j) && this.f5181l == kVar.f5181l && this.f5187r == kVar.f5187r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int hashCode = ((((this.f5170a.hashCode() * 31) + this.f5171b.hashCode()) * 31) + this.f5172c.hashCode()) * 31;
        String str = this.f5173d;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int hashCode2 = (((((hashCode + i6) * 31) + this.f5174e.hashCode()) * 31) + this.f5175f.hashCode()) * 31;
        long j6 = this.f5176g;
        int i7 = (hashCode2 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f5177h;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.f5178i;
        int hashCode3 = (((((((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f5179j.hashCode()) * 31) + this.f5180k) * 31) + this.f5181l.hashCode()) * 31;
        long j9 = this.f5182m;
        int i9 = (hashCode3 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f5183n;
        int i10 = (i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f5184o;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f5185p;
        return ((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f5186q ? 1 : 0)) * 31) + this.f5187r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f5170a + "}";
    }

    public k(k kVar) {
        this.f5171b = o.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.f4973c;
        this.f5174e = dVar;
        this.f5175f = dVar;
        this.f5179j = androidx.work.b.f4952i;
        this.f5181l = androidx.work.a.EXPONENTIAL;
        this.f5182m = 30000L;
        this.f5185p = -1L;
        this.f5187r = androidx.work.l.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f5170a = kVar.f5170a;
        this.f5172c = kVar.f5172c;
        this.f5171b = kVar.f5171b;
        this.f5173d = kVar.f5173d;
        this.f5174e = new androidx.work.d(kVar.f5174e);
        this.f5175f = new androidx.work.d(kVar.f5175f);
        this.f5176g = kVar.f5176g;
        this.f5177h = kVar.f5177h;
        this.f5178i = kVar.f5178i;
        this.f5179j = new androidx.work.b(kVar.f5179j);
        this.f5180k = kVar.f5180k;
        this.f5181l = kVar.f5181l;
        this.f5182m = kVar.f5182m;
        this.f5183n = kVar.f5183n;
        this.f5184o = kVar.f5184o;
        this.f5185p = kVar.f5185p;
        this.f5186q = kVar.f5186q;
        this.f5187r = kVar.f5187r;
    }
}
