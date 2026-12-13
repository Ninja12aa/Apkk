package S0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import v0.AbstractC1341D;
import v0.C1338A;
import v0.C1371n;
import v0.C1372o;
import v0.C1376s;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1381x;
import x4.AbstractC1451L;
import x4.C1448I;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class p0 extends AbstractC0251a {

    /* renamed from: w, reason: collision with root package name */
    public static final C1372o f6133w;

    /* renamed from: x, reason: collision with root package name */
    public static final C1381x f6134x;

    /* renamed from: y, reason: collision with root package name */
    public static final byte[] f6135y;

    /* renamed from: u, reason: collision with root package name */
    public final long f6136u;

    /* renamed from: v, reason: collision with root package name */
    public C1381x f6137v;

    static {
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("audio/raw");
        c1371n.f16910E = 2;
        c1371n.f16911F = 44100;
        c1371n.f16912G = 2;
        C1372o c1372o = new C1372o(c1371n);
        f6133w = c1372o;
        a1.u uVar = new a1.u();
        C1448I c1448i = AbstractC1451L.f17499b;
        x4.i0 i0Var = x4.i0.f17552e;
        List list = Collections.EMPTY_LIST;
        x4.i0 i0Var2 = x4.i0.f17552e;
        G0.t tVar = new G0.t();
        C1379v c1379v = C1379v.f17008a;
        Uri uri = Uri.EMPTY;
        f6134x = new C1381x("SilenceMediaSource", new C1376s(uVar), uri != null ? new C1378u(uri, c1372o.f16970n, null, list, i0Var2, null, -9223372036854775807L) : null, new C1377t(tVar), C1338A.f16729B, c1379v);
        f6135y = new byte[4096];
    }

    public p0(long j9, C1381x c1381x) {
        AbstractC1506a.c(j9 >= 0);
        this.f6136u = j9;
        this.f6137v = c1381x;
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        return new n0(this.f6136u);
    }

    @Override // S0.AbstractC0251a
    public final synchronized C1381x j() {
        return this.f6137v;
    }

    @Override // S0.AbstractC0251a
    public final void n(A0.B b9) {
        o(new q0(this.f6136u, true, false, j()));
    }

    @Override // S0.AbstractC0251a
    public final synchronized void w(C1381x c1381x) {
        this.f6137v = c1381x;
    }

    @Override // S0.AbstractC0251a
    public final void l() {
    }

    @Override // S0.AbstractC0251a
    public final void t() {
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
    }
}
