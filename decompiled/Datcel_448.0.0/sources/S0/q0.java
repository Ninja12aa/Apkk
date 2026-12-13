package S0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import v0.AbstractC1352O;
import v0.C1338A;
import v0.C1350M;
import v0.C1351N;
import v0.C1359b;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1381x;
import x4.AbstractC1451L;
import x4.C1448I;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class q0 extends AbstractC1352O {

    /* renamed from: n, reason: collision with root package name */
    public static final Object f6138n = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final long f6139b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6140c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6141d;

    /* renamed from: e, reason: collision with root package name */
    public final long f6142e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6143f;

    /* renamed from: g, reason: collision with root package name */
    public final long f6144g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f6145h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f6146i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f6147j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f6148k;
    public final C1381x l;
    public final C1377t m;

    static {
        a1.u uVar = new a1.u();
        C1448I c1448i = AbstractC1451L.f17499b;
        x4.i0 i0Var = x4.i0.f17552e;
        List list = Collections.EMPTY_LIST;
        x4.i0 i0Var2 = x4.i0.f17552e;
        G0.t tVar = new G0.t();
        C1379v c1379v = C1379v.f17008a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new C1378u(uri, null, null, list, i0Var2, null, -9223372036854775807L);
        }
        uVar.a();
        tVar.a();
        C1338A c1338a = C1338A.f16729B;
    }

    public q0(long j9, boolean z8, boolean z9, C1381x c1381x) {
        this(j9, j9, 0L, 0L, z8, false, z9, null, c1381x);
    }

    @Override // v0.AbstractC1352O
    public final int b(Object obj) {
        return f6138n.equals(obj) ? 0 : -1;
    }

    @Override // v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        AbstractC1506a.f(i9, 1);
        Object obj = z8 ? f6138n : null;
        long j9 = -this.f6143f;
        c1350m.getClass();
        c1350m.h(null, obj, 0, this.f6141d, j9, C1359b.f16869c, false);
        return c1350m;
    }

    @Override // v0.AbstractC1352O
    public final int h() {
        return 1;
    }

    @Override // v0.AbstractC1352O
    public final Object l(int i9) {
        AbstractC1506a.f(i9, 1);
        return f6138n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r1 > r3) goto L10;
     */
    @Override // v0.AbstractC1352O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        long j10;
        AbstractC1506a.f(i9, 1);
        long j11 = this.f6144g;
        boolean z8 = this.f6146i;
        if (z8 && !this.f6147j && j9 != 0) {
            long j12 = this.f6142e;
            if (j12 != -9223372036854775807L) {
                j11 += j9;
            }
            j10 = -9223372036854775807L;
            Object obj = C1351N.f16787q;
            c1351n.b(this.l, this.f6148k, this.f6139b, this.f6140c, -9223372036854775807L, this.f6145h, z8, this.m, j10, this.f6142e, 0, this.f6143f);
            return c1351n;
        }
        j10 = j11;
        Object obj2 = C1351N.f16787q;
        c1351n.b(this.l, this.f6148k, this.f6139b, this.f6140c, -9223372036854775807L, this.f6145h, z8, this.m, j10, this.f6142e, 0, this.f6143f);
        return c1351n;
    }

    @Override // v0.AbstractC1352O
    public final int o() {
        return 1;
    }

    public q0(long j9, long j10, long j11, long j12, boolean z8, boolean z9, boolean z10, Object obj, C1381x c1381x) {
        this(-9223372036854775807L, -9223372036854775807L, j9, j10, j11, j12, z8, z9, false, obj, c1381x, z10 ? c1381x.f17011c : null);
    }

    public q0(long j9, long j10, long j11, long j12, long j13, long j14, boolean z8, boolean z9, boolean z10, Object obj, C1381x c1381x, C1377t c1377t) {
        this.f6139b = j9;
        this.f6140c = j10;
        this.f6141d = j11;
        this.f6142e = j12;
        this.f6143f = j13;
        this.f6144g = j14;
        this.f6145h = z8;
        this.f6146i = z9;
        this.f6147j = z10;
        this.f6148k = obj;
        c1381x.getClass();
        this.l = c1381x;
        this.m = c1377t;
    }
}
