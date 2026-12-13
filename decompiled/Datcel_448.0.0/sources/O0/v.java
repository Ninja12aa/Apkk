package O0;

import S0.AbstractC0251a;
import S0.q0;
import android.net.Uri;
import java.util.ArrayList;
import javax.net.SocketFactory;
import v0.AbstractC1352O;
import v0.AbstractC1382y;
import v0.C1378u;
import v0.C1381x;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class v extends AbstractC0251a {

    /* renamed from: A, reason: collision with root package name */
    public boolean f4947A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4948B;

    /* renamed from: C, reason: collision with root package name */
    public C1381x f4949C;

    /* renamed from: u, reason: collision with root package name */
    public final InterfaceC0193d f4950u;

    /* renamed from: v, reason: collision with root package name */
    public final String f4951v = "AndroidXMedia3/1.8.0";

    /* renamed from: w, reason: collision with root package name */
    public final Uri f4952w;

    /* renamed from: x, reason: collision with root package name */
    public final SocketFactory f4953x;

    /* renamed from: y, reason: collision with root package name */
    public long f4954y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f4955z;

    static {
        AbstractC1382y.a("media3.exoplayer.rtsp");
    }

    public v(C1381x c1381x, InterfaceC0193d interfaceC0193d, SocketFactory socketFactory) {
        this.f4949C = c1381x;
        this.f4950u = interfaceC0193d;
        C1378u c1378u = c1381x.f17010b;
        c1378u.getClass();
        Uri uri = c1378u.f17002a;
        String scheme = uri.getScheme();
        if (scheme != null && s8.k.g("rtspt", scheme)) {
            uri = Uri.parse("rtsp" + uri.toString().substring(5));
        }
        this.f4952w = uri;
        this.f4953x = socketFactory;
        this.f4954y = -9223372036854775807L;
        this.f4948B = true;
    }

    @Override // S0.AbstractC0251a
    public final S0.H b(S0.J j9, W0.e eVar, long j10) {
        E0.x xVar = new E0.x(this, 10);
        return new s(eVar, this.f4950u, this.f4952w, xVar, this.f4951v, this.f4953x);
    }

    @Override // S0.AbstractC0251a
    public final synchronized C1381x j() {
        return this.f4949C;
    }

    @Override // S0.AbstractC0251a
    public final void n(A0.B b9) {
        x();
    }

    @Override // S0.AbstractC0251a
    public final void q(S0.H h9) {
        s sVar = (s) h9;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = sVar.f4937e;
            if (i9 >= arrayList.size()) {
                AbstractC1527v.g(sVar.f4936d);
                sVar.f4928E = true;
                return;
            }
            r rVar = (r) arrayList.get(i9);
            if (!rVar.f4922e) {
                rVar.f4919b.e(null);
                rVar.f4920c.A();
                rVar.f4922e = true;
            }
            i9++;
        }
    }

    @Override // S0.AbstractC0251a
    public final synchronized void w(C1381x c1381x) {
        this.f4949C = c1381x;
    }

    public final void x() {
        AbstractC1352O q0Var = new q0(this.f4954y, this.f4955z, this.f4947A, j());
        if (this.f4948B) {
            q0Var = new t(q0Var, 0);
        }
        o(q0Var);
    }

    @Override // S0.AbstractC0251a
    public final void l() {
    }

    @Override // S0.AbstractC0251a
    public final void t() {
    }
}
