package v0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import u7.AbstractC1330t;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1527v;

/* renamed from: v0.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1351N {

    /* renamed from: q, reason: collision with root package name */
    public static final Object f16787q = new Object();

    /* renamed from: r, reason: collision with root package name */
    public static final C1381x f16788r;

    /* renamed from: b, reason: collision with root package name */
    public Object f16790b;

    /* renamed from: d, reason: collision with root package name */
    public Object f16792d;

    /* renamed from: e, reason: collision with root package name */
    public long f16793e;

    /* renamed from: f, reason: collision with root package name */
    public long f16794f;

    /* renamed from: g, reason: collision with root package name */
    public long f16795g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16796h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f16797i;

    /* renamed from: j, reason: collision with root package name */
    public C1377t f16798j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16799k;
    public long l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public int f16800n;

    /* renamed from: o, reason: collision with root package name */
    public int f16801o;

    /* renamed from: p, reason: collision with root package name */
    public long f16802p;

    /* renamed from: a, reason: collision with root package name */
    public Object f16789a = f16787q;

    /* renamed from: c, reason: collision with root package name */
    public C1381x f16791c = f16788r;

    static {
        a1.u uVar = new a1.u();
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        List list = Collections.EMPTY_LIST;
        i0 i0Var2 = i0.f17552e;
        G0.t tVar = new G0.t();
        C1379v c1379v = C1379v.f17008a;
        Uri uri = Uri.EMPTY;
        f16788r = new C1381x("androidx.media3.common.Timeline", new C1376s(uVar), uri != null ? new C1378u(uri, null, null, list, i0Var2, null, -9223372036854775807L) : null, new C1377t(tVar), C1338A.f16729B, c1379v);
        AbstractC1330t.g(1, 2, 3, 4, 5);
        AbstractC1330t.g(6, 7, 8, 9, 10);
        AbstractC1527v.F(11);
        AbstractC1527v.F(12);
        AbstractC1527v.F(13);
    }

    public final boolean a() {
        return this.f16798j != null;
    }

    public final void b(C1381x c1381x, Object obj, long j9, long j10, long j11, boolean z8, boolean z9, C1377t c1377t, long j12, long j13, int i9, long j14) {
        C1378u c1378u;
        this.f16789a = f16787q;
        this.f16791c = c1381x != null ? c1381x : f16788r;
        this.f16790b = (c1381x == null || (c1378u = c1381x.f17010b) == null) ? null : c1378u.f17006e;
        this.f16792d = obj;
        this.f16793e = j9;
        this.f16794f = j10;
        this.f16795g = j11;
        this.f16796h = z8;
        this.f16797i = z9;
        this.f16798j = c1377t;
        this.l = j12;
        this.m = j13;
        this.f16800n = 0;
        this.f16801o = i9;
        this.f16802p = j14;
        this.f16799k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1351N.class.equals(obj.getClass())) {
            return false;
        }
        C1351N c1351n = (C1351N) obj;
        return Objects.equals(this.f16789a, c1351n.f16789a) && Objects.equals(this.f16791c, c1351n.f16791c) && Objects.equals(this.f16792d, c1351n.f16792d) && Objects.equals(this.f16798j, c1351n.f16798j) && this.f16793e == c1351n.f16793e && this.f16794f == c1351n.f16794f && this.f16795g == c1351n.f16795g && this.f16796h == c1351n.f16796h && this.f16797i == c1351n.f16797i && this.f16799k == c1351n.f16799k && this.l == c1351n.l && this.m == c1351n.m && this.f16800n == c1351n.f16800n && this.f16801o == c1351n.f16801o && this.f16802p == c1351n.f16802p;
    }

    public final int hashCode() {
        int hashCode = (this.f16791c.hashCode() + ((this.f16789a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f16792d;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C1377t c1377t = this.f16798j;
        int hashCode3 = (hashCode2 + (c1377t != null ? c1377t.hashCode() : 0)) * 31;
        long j9 = this.f16793e;
        int i9 = (hashCode3 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f16794f;
        int i10 = (i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f16795g;
        int i11 = (((((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f16796h ? 1 : 0)) * 31) + (this.f16797i ? 1 : 0)) * 31) + (this.f16799k ? 1 : 0)) * 31;
        long j12 = this.l;
        int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.m;
        int i13 = (((((i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + this.f16800n) * 31) + this.f16801o) * 31;
        long j14 = this.f16802p;
        return i13 + ((int) (j14 ^ (j14 >>> 32)));
    }
}
