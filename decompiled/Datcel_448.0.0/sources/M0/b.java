package M0;

import A0.l;
import C0.AbstractC0013f;
import C0.C0030x;
import C0.I;
import C0.L;
import C0.u0;
import S0.J;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j1.C0856a;
import java.util.ArrayList;
import v0.C1338A;
import v0.C1340C;
import v0.C1372o;
import v0.C1383z;
import v0.InterfaceC1339B;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1517l;

/* loaded from: classes.dex */
public final class b extends AbstractC0013f implements Handler.Callback {

    /* renamed from: F, reason: collision with root package name */
    public final a f4349F;

    /* renamed from: G, reason: collision with root package name */
    public final I f4350G;

    /* renamed from: H, reason: collision with root package name */
    public final Handler f4351H;

    /* renamed from: I, reason: collision with root package name */
    public final C0856a f4352I;

    /* renamed from: J, reason: collision with root package name */
    public android.support.v4.media.session.b f4353J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f4354K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f4355L;

    /* renamed from: M, reason: collision with root package name */
    public long f4356M;

    /* renamed from: N, reason: collision with root package name */
    public C1340C f4357N;

    /* renamed from: O, reason: collision with root package name */
    public long f4358O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(I i9, Looper looper) {
        super(5);
        a aVar = a.f4348a;
        this.f4350G = i9;
        this.f4351H = looper == null ? null : new Handler(looper, this);
        this.f4349F = aVar;
        this.f4352I = new C0856a(1);
        this.f4358O = -9223372036854775807L;
    }

    @Override // C0.AbstractC0013f
    public final void I() {
        this.f4357N = null;
        this.f4353J = null;
        this.f4358O = -9223372036854775807L;
    }

    @Override // C0.AbstractC0013f
    public final void K(long j9, boolean z8) {
        this.f4357N = null;
        this.f4354K = false;
        this.f4355L = false;
    }

    @Override // C0.AbstractC0013f
    public final void P(C1372o[] c1372oArr, long j9, long j10, J j11) {
        this.f4353J = this.f4349F.a(c1372oArr[0]);
        C1340C c1340c = this.f4357N;
        if (c1340c != null) {
            long j12 = this.f4358O;
            long j13 = c1340c.f16756b;
            long j14 = (j12 + j13) - j10;
            if (j13 != j14) {
                c1340c = new C1340C(j14, c1340c.f16755a);
            }
            this.f4357N = c1340c;
        }
        this.f4358O = j10;
    }

    public final void R(C1340C c1340c, ArrayList arrayList) {
        int i9 = 0;
        while (true) {
            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
            if (i9 >= interfaceC1339BArr.length) {
                return;
            }
            C1372o a2 = interfaceC1339BArr[i9].a();
            if (a2 != null) {
                a aVar = this.f4349F;
                if (aVar.b(a2)) {
                    android.support.v4.media.session.b a4 = aVar.a(a2);
                    byte[] b9 = interfaceC1339BArr[i9].b();
                    b9.getClass();
                    C0856a c0856a = this.f4352I;
                    c0856a.A();
                    c0856a.C(b9.length);
                    c0856a.f253e.put(b9);
                    c0856a.D();
                    C1340C i10 = a4.i(c0856a);
                    if (i10 != null) {
                        R(i10, arrayList);
                    }
                    i9++;
                }
            }
            arrayList.add(interfaceC1339BArr[i9]);
            i9++;
        }
    }

    public final long S(long j9) {
        AbstractC1506a.i(j9 != -9223372036854775807L);
        AbstractC1506a.i(this.f4358O != -9223372036854775807L);
        return j9 - this.f4358O;
    }

    @Override // C0.AbstractC0013f, C0.t0
    public final boolean b() {
        return this.f4355L;
    }

    @Override // C0.t0
    public final void c(long j9, long j10) {
        boolean z8 = true;
        while (z8) {
            int i9 = 0;
            if (!this.f4354K && this.f4357N == null) {
                C0856a c0856a = this.f4352I;
                c0856a.A();
                l lVar = this.f855c;
                lVar.I();
                int Q8 = Q(lVar, c0856a, 0);
                if (Q8 == -4) {
                    if (c0856a.p(4)) {
                        this.f4354K = true;
                    } else if (c0856a.f255t >= this.f864y) {
                        c0856a.f13376w = this.f4356M;
                        c0856a.D();
                        android.support.v4.media.session.b bVar = this.f4353J;
                        String str = AbstractC1527v.f17731a;
                        C1340C i10 = bVar.i(c0856a);
                        if (i10 != null) {
                            ArrayList arrayList = new ArrayList(i10.f16755a.length);
                            R(i10, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f4357N = new C1340C(S(c0856a.f255t), (InterfaceC1339B[]) arrayList.toArray(new InterfaceC1339B[0]));
                            }
                        }
                    }
                } else if (Q8 == -5) {
                    C1372o c1372o = (C1372o) lVar.f51c;
                    c1372o.getClass();
                    this.f4356M = c1372o.f16975s;
                }
            }
            C1340C c1340c = this.f4357N;
            if (c1340c == null || c1340c.f16756b > S(j9)) {
                z8 = false;
            } else {
                C1340C c1340c2 = this.f4357N;
                Handler handler = this.f4351H;
                if (handler != null) {
                    handler.obtainMessage(1, c1340c2).sendToTarget();
                } else {
                    I i11 = this.f4350G;
                    L l = i11.f636a;
                    C1383z a2 = l.d0.a();
                    while (true) {
                        InterfaceC1339B[] interfaceC1339BArr = c1340c2.f16755a;
                        if (i9 >= interfaceC1339BArr.length) {
                            break;
                        }
                        interfaceC1339BArr[i9].c(a2);
                        i9++;
                    }
                    l.d0 = new C1338A(a2);
                    C1338A n2 = l.n();
                    boolean equals = n2.equals(l.f654N);
                    C1517l c1517l = l.m;
                    if (!equals) {
                        l.f654N = n2;
                        c1517l.c(14, new C0030x(i11, 3));
                    }
                    c1517l.c(28, new C0030x(c1340c2, 4));
                    c1517l.b();
                }
                this.f4357N = null;
                z8 = true;
            }
            if (this.f4354K && this.f4357N == null) {
                this.f4355L = true;
            }
        }
    }

    @Override // C0.u0
    public final int e(C1372o c1372o) {
        if (this.f4349F.b(c1372o)) {
            return u0.A(c1372o.f16958O == 0 ? 4 : 2, 0, 0, 0);
        }
        return u0.A(0, 0, 0, 0);
    }

    @Override // C0.t0
    public final boolean f() {
        return true;
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        C1340C c1340c = (C1340C) message.obj;
        I i9 = this.f4350G;
        L l = i9.f636a;
        C1383z a2 = l.d0.a();
        int i10 = 0;
        while (true) {
            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
            if (i10 >= interfaceC1339BArr.length) {
                break;
            }
            interfaceC1339BArr[i10].c(a2);
            i10++;
        }
        l.d0 = new C1338A(a2);
        C1338A n2 = l.n();
        boolean equals = n2.equals(l.f654N);
        C1517l c1517l = l.m;
        if (!equals) {
            l.f654N = n2;
            c1517l.c(14, new C0030x(i9, 3));
        }
        c1517l.c(28, new C0030x(c1340c, 4));
        c1517l.b();
        return true;
    }
}
