package F0;

import S0.e0;
import S0.i0;
import a1.H;
import a1.I;
import android.os.Handler;
import j1.C0856a;
import l1.C0968a;
import v0.C1340C;
import v0.C1342E;
import v0.C1372o;
import v0.InterfaceC1365h;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class r implements I {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f2211a;

    /* renamed from: b, reason: collision with root package name */
    public final A0.l f2212b = new A0.l(3, false);

    /* renamed from: c, reason: collision with root package name */
    public final C0856a f2213c = new C0856a(1);

    /* renamed from: d, reason: collision with root package name */
    public long f2214d = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f2215e;

    public r(s sVar, W0.e eVar) {
        this.f2215e = sVar;
        this.f2211a = new i0(eVar, null, null);
    }

    @Override // a1.I
    public final int a(InterfaceC1365h interfaceC1365h, int i9, boolean z8) {
        return this.f2211a.a(interfaceC1365h, i9, z8);
    }

    @Override // a1.I
    public final void b(long j9, int i9, int i10, int i11, H h9) {
        long f9;
        long j10;
        this.f2211a.b(j9, i9, i10, i11, h9);
        while (this.f2211a.u(false)) {
            C0856a c0856a = this.f2213c;
            c0856a.A();
            if (this.f2211a.z(this.f2212b, c0856a, 0, false) == -4) {
                c0856a.D();
            } else {
                c0856a = null;
            }
            if (c0856a != null) {
                long j11 = c0856a.f255t;
                C1340C i12 = this.f2215e.f2218c.i(c0856a);
                if (i12 != null) {
                    C0968a c0968a = (C0968a) i12.f16755a[0];
                    String str = c0968a.f14020a;
                    String str2 = c0968a.f14021b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j10 = AbstractC1527v.P(AbstractC1527v.o(c0968a.f14024e));
                        } catch (C1342E unused) {
                            j10 = -9223372036854775807L;
                        }
                        if (j10 != -9223372036854775807L) {
                            q qVar = new q(j11, j10);
                            Handler handler = this.f2215e.f2219d;
                            handler.sendMessage(handler.obtainMessage(1, qVar));
                        }
                    }
                }
            }
        }
        i0 i0Var = this.f2211a;
        e0 e0Var = i0Var.f6077a;
        synchronized (i0Var) {
            int i13 = i0Var.f6093s;
            f9 = i13 == 0 ? -1L : i0Var.f(i13);
        }
        e0Var.b(f9);
    }

    @Override // a1.I
    public final void c(C1372o c1372o) {
        this.f2211a.c(c1372o);
    }

    @Override // a1.I
    public final void d(C1521p c1521p, int i9, int i10) {
        this.f2211a.d(c1521p, i9, 0);
    }
}
