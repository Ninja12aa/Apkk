package U0;

import A0.l;
import B0.g;
import C0.AbstractC0013f;
import C0.C0030x;
import C0.I;
import C0.L;
import C0.u0;
import D0.n;
import S0.J;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import p7.C1073K;
import u7.C1303K;
import v0.AbstractC1341D;
import v0.C1372o;
import x1.C1436a;
import x1.i;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import y1.C1530c;
import y1.C1533f;

/* loaded from: classes.dex */
public final class f extends AbstractC0013f implements Handler.Callback {

    /* renamed from: F, reason: collision with root package name */
    public final C1073K f6730F;

    /* renamed from: G, reason: collision with root package name */
    public final g f6731G;

    /* renamed from: H, reason: collision with root package name */
    public a f6732H;

    /* renamed from: I, reason: collision with root package name */
    public final n f6733I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6734J;

    /* renamed from: K, reason: collision with root package name */
    public int f6735K;

    /* renamed from: L, reason: collision with root package name */
    public x1.e f6736L;

    /* renamed from: M, reason: collision with root package name */
    public i f6737M;

    /* renamed from: N, reason: collision with root package name */
    public x1.c f6738N;

    /* renamed from: O, reason: collision with root package name */
    public x1.c f6739O;
    public int P;

    /* renamed from: Q, reason: collision with root package name */
    public final Handler f6740Q;

    /* renamed from: R, reason: collision with root package name */
    public final I f6741R;

    /* renamed from: S, reason: collision with root package name */
    public final l f6742S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f6743T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f6744U;

    /* renamed from: V, reason: collision with root package name */
    public C1372o f6745V;

    /* renamed from: W, reason: collision with root package name */
    public long f6746W;

    /* renamed from: X, reason: collision with root package name */
    public long f6747X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(I i9, Looper looper) {
        super(3);
        n nVar = e.f6729i;
        this.f6741R = i9;
        this.f6740Q = looper == null ? null : new Handler(looper, this);
        this.f6733I = nVar;
        this.f6730F = new C1073K();
        this.f6731G = new g(1);
        this.f6742S = new l(3, false);
        this.f6747X = -9223372036854775807L;
        this.f6746W = -9223372036854775807L;
    }

    @Override // C0.AbstractC0013f
    public final void I() {
        this.f6745V = null;
        this.f6747X = -9223372036854775807L;
        i0 i0Var = i0.f17552e;
        T(this.f6746W);
        x0.c cVar = new x0.c(i0Var);
        Handler handler = this.f6740Q;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            V(cVar);
        }
        this.f6746W = -9223372036854775807L;
        if (this.f6736L != null) {
            W();
            x1.e eVar = this.f6736L;
            eVar.getClass();
            eVar.release();
            this.f6736L = null;
            this.f6735K = 0;
        }
    }

    @Override // C0.AbstractC0013f
    public final void K(long j9, boolean z8) {
        this.f6746W = j9;
        a aVar = this.f6732H;
        if (aVar != null) {
            aVar.clear();
        }
        i0 i0Var = i0.f17552e;
        T(this.f6746W);
        x0.c cVar = new x0.c(i0Var);
        Handler handler = this.f6740Q;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            V(cVar);
        }
        this.f6743T = false;
        this.f6744U = false;
        this.f6747X = -9223372036854775807L;
        C1372o c1372o = this.f6745V;
        if (c1372o == null || Objects.equals(c1372o.f16970n, "application/x-media3-cues")) {
            return;
        }
        if (this.f6735K == 0) {
            W();
            x1.e eVar = this.f6736L;
            eVar.getClass();
            eVar.flush();
            eVar.b(this.f864y);
            return;
        }
        W();
        x1.e eVar2 = this.f6736L;
        eVar2.getClass();
        eVar2.release();
        this.f6736L = null;
        this.f6735K = 0;
        U();
    }

    @Override // C0.AbstractC0013f
    public final void P(C1372o[] c1372oArr, long j9, long j10, J j11) {
        C1372o c1372o = c1372oArr[0];
        this.f6745V = c1372o;
        if (Objects.equals(c1372o.f16970n, "application/x-media3-cues")) {
            this.f6732H = this.f6745V.f16955L == 1 ? new c() : new d();
            return;
        }
        R();
        if (this.f6736L != null) {
            this.f6735K = 1;
        } else {
            U();
        }
    }

    public final void R() {
        AbstractC1506a.h("Legacy decoding is disabled, can't handle " + this.f6745V.f16970n + " samples (expected application/x-media3-cues).", Objects.equals(this.f6745V.f16970n, "application/cea-608") || Objects.equals(this.f6745V.f16970n, "application/x-mp4-cea-608") || Objects.equals(this.f6745V.f16970n, "application/cea-708"));
    }

    public final long S() {
        if (this.P == -1) {
            return Long.MAX_VALUE;
        }
        this.f6738N.getClass();
        if (this.P >= this.f6738N.d()) {
            return Long.MAX_VALUE;
        }
        return this.f6738N.b(this.P);
    }

    public final long T(long j9) {
        AbstractC1506a.i(j9 != -9223372036854775807L);
        return j9 - this.f863x;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U() {
        x1.e bVar;
        char c3 = 1;
        this.f6734J = true;
        C1372o c1372o = this.f6745V;
        c1372o.getClass();
        n nVar = this.f6733I;
        nVar.getClass();
        String str = c1372o.f16970n;
        if (str != null) {
            int i9 = c1372o.f16954K;
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1566015601:
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                case 1:
                    bVar = new C1530c(str, i9);
                    break;
                case 2:
                    bVar = new C1533f(i9, c1372o.f16973q);
                    break;
            }
            this.f6736L = bVar;
            bVar.b(this.f864y);
        }
        C1073K c1073k = (C1073K) nVar.f1314b;
        if (!c1073k.e(c1372o)) {
            throw new IllegalArgumentException(U4.e.h("Attempted to create decoder for unsupported MIME type: ", str));
        }
        x1.l h9 = c1073k.h(c1372o);
        h9.getClass().getSimpleName().concat("Decoder");
        bVar = new b(h9);
        this.f6736L = bVar;
        bVar.b(this.f864y);
    }

    public final void V(x0.c cVar) {
        i0 i0Var = cVar.f17420a;
        I i9 = this.f6741R;
        i9.f636a.m.e(27, new C0030x(i0Var, 5));
        L l = i9.f636a;
        l.getClass();
        l.m.e(27, new C0030x(cVar, 2));
    }

    public final void W() {
        this.f6737M = null;
        this.P = -1;
        x1.c cVar = this.f6738N;
        if (cVar != null) {
            cVar.B();
            this.f6738N = null;
        }
        x1.c cVar2 = this.f6739O;
        if (cVar2 != null) {
            cVar2.B();
            this.f6739O = null;
        }
    }

    @Override // C0.AbstractC0013f, C0.t0
    public final boolean b() {
        return this.f6744U;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0240 A[EXC_TOP_SPLITTER, LOOP:2: B:99:0x0240->B:120:0x0240, LOOP_START, SYNTHETIC] */
    @Override // C0.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(long j9, long j10) {
        boolean z8;
        l lVar;
        boolean z9;
        long j11;
        if (this.f848A) {
            long j12 = this.f6747X;
            if (j12 != -9223372036854775807L && j9 >= j12) {
                W();
                this.f6744U = true;
            }
        }
        if (this.f6744U) {
            return;
        }
        C1372o c1372o = this.f6745V;
        c1372o.getClass();
        boolean equals = Objects.equals(c1372o.f16970n, "application/x-media3-cues");
        Handler handler = this.f6740Q;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        l lVar2 = this.f6742S;
        if (equals) {
            this.f6732H.getClass();
            if (!this.f6743T) {
                g gVar = this.f6731G;
                if (Q(lVar2, gVar, 0) == -4) {
                    if (gVar.p(4)) {
                        this.f6743T = true;
                    } else {
                        gVar.D();
                        ByteBuffer byteBuffer = gVar.f253e;
                        byteBuffer.getClass();
                        long j13 = gVar.f255t;
                        byte[] array = byteBuffer.array();
                        int arrayOffset = byteBuffer.arrayOffset();
                        int limit = byteBuffer.limit();
                        this.f6730F.getClass();
                        Parcel obtain = Parcel.obtain();
                        obtain.unmarshall(array, arrayOffset, limit);
                        obtain.setDataPosition(0);
                        Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
                        obtain.recycle();
                        ArrayList parcelableArrayList = readBundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        C1303K c1303k = new C1303K(8);
                        C1447H C8 = AbstractC1451L.C();
                        for (int i9 = 0; i9 < parcelableArrayList.size(); i9++) {
                            Bundle bundle = (Bundle) parcelableArrayList.get(i9);
                            bundle.getClass();
                            C8.a(c1303k.apply(bundle));
                        }
                        C1436a c1436a = new C1436a(j13, readBundle.getLong("d"), C8.f());
                        gVar.A();
                        z10 = this.f6732H.d(c1436a, j9);
                    }
                }
            }
            long b9 = this.f6732H.b(this.f6746W);
            if (b9 == Long.MIN_VALUE && this.f6743T && !z10) {
                this.f6744U = true;
            }
            if (b9 != Long.MIN_VALUE && b9 <= j9) {
                z10 = true;
            }
            if (z10) {
                AbstractC1451L a2 = this.f6732H.a(j9);
                long c3 = this.f6732H.c(j9);
                T(c3);
                x0.c cVar = new x0.c(a2);
                if (handler != null) {
                    handler.obtainMessage(1, cVar).sendToTarget();
                } else {
                    V(cVar);
                }
                this.f6732H.f(c3);
            }
            this.f6746W = j9;
            return;
        }
        R();
        this.f6746W = j9;
        if (this.f6739O == null) {
            x1.e eVar = this.f6736L;
            eVar.getClass();
            eVar.c(j9);
            try {
                x1.e eVar2 = this.f6736L;
                eVar2.getClass();
                this.f6739O = (x1.c) eVar2.d();
            } catch (x1.f e9) {
                AbstractC1506a.n("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f6745V, e9);
                i0 i0Var = i0.f17552e;
                T(this.f6746W);
                x0.c cVar2 = new x0.c(i0Var);
                if (handler != null) {
                    handler.obtainMessage(1, cVar2).sendToTarget();
                } else {
                    V(cVar2);
                }
                W();
                x1.e eVar3 = this.f6736L;
                eVar3.getClass();
                eVar3.release();
                this.f6736L = null;
                this.f6735K = 0;
                U();
                return;
            }
        }
        if (this.f860u != 2) {
            return;
        }
        if (this.f6738N != null) {
            long S8 = S();
            z8 = false;
            while (S8 <= j9) {
                this.P++;
                S8 = S();
                z8 = true;
            }
        } else {
            z8 = false;
        }
        x1.c cVar3 = this.f6739O;
        if (cVar3 != null) {
            if (!cVar3.p(4)) {
                lVar = lVar2;
                z9 = z8;
                if (cVar3.f258c <= j9) {
                    x1.c cVar4 = this.f6738N;
                    if (cVar4 != null) {
                        cVar4.B();
                    }
                    this.P = cVar3.a(j9);
                    this.f6738N = cVar3;
                    this.f6739O = null;
                    z9 = true;
                }
                if (z9) {
                    this.f6738N.getClass();
                    int a4 = this.f6738N.a(j9);
                    if (a4 == 0 || this.f6738N.d() == 0) {
                        j11 = this.f6738N.f258c;
                    } else if (a4 == -1) {
                        x1.c cVar5 = this.f6738N;
                        j11 = cVar5.b(cVar5.d() - 1);
                    } else {
                        j11 = this.f6738N.b(a4 - 1);
                    }
                    T(j11);
                    x0.c cVar6 = new x0.c(this.f6738N.c(j9));
                    if (handler != null) {
                        handler.obtainMessage(1, cVar6).sendToTarget();
                    } else {
                        V(cVar6);
                    }
                }
                if (this.f6735K != 2) {
                    return;
                }
                while (!this.f6743T) {
                    try {
                        i iVar = this.f6737M;
                        if (iVar == null) {
                            x1.e eVar4 = this.f6736L;
                            eVar4.getClass();
                            iVar = (i) eVar4.e();
                            if (iVar == null) {
                                return;
                            } else {
                                this.f6737M = iVar;
                            }
                        }
                        if (this.f6735K == 1) {
                            iVar.f240b = 4;
                            x1.e eVar5 = this.f6736L;
                            eVar5.getClass();
                            eVar5.a(iVar);
                            this.f6737M = null;
                            this.f6735K = 2;
                            return;
                        }
                        int Q8 = Q(lVar, iVar, 0);
                        if (Q8 == -4) {
                            if (iVar.p(4)) {
                                this.f6743T = true;
                                this.f6734J = false;
                            } else {
                                C1372o c1372o2 = (C1372o) lVar.f51c;
                                if (c1372o2 == null) {
                                    return;
                                }
                                iVar.f17461w = c1372o2.f16975s;
                                iVar.D();
                                this.f6734J &= !iVar.p(1);
                            }
                            if (!this.f6734J) {
                                x1.e eVar6 = this.f6736L;
                                eVar6.getClass();
                                eVar6.a(iVar);
                                this.f6737M = null;
                            }
                        } else if (Q8 == -3) {
                            return;
                        }
                    } catch (x1.f e10) {
                        AbstractC1506a.n("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f6745V, e10);
                        i0 i0Var2 = i0.f17552e;
                        T(this.f6746W);
                        x0.c cVar7 = new x0.c(i0Var2);
                        if (handler != null) {
                            handler.obtainMessage(1, cVar7).sendToTarget();
                        } else {
                            V(cVar7);
                        }
                        W();
                        x1.e eVar7 = this.f6736L;
                        eVar7.getClass();
                        eVar7.release();
                        this.f6736L = null;
                        this.f6735K = 0;
                        U();
                        return;
                    }
                }
                return;
            }
            if (!z8 && S() == Long.MAX_VALUE) {
                if (this.f6735K == 2) {
                    W();
                    x1.e eVar8 = this.f6736L;
                    eVar8.getClass();
                    eVar8.release();
                    this.f6736L = null;
                    this.f6735K = 0;
                    U();
                } else {
                    W();
                    this.f6744U = true;
                }
            }
        }
        lVar = lVar2;
        z9 = z8;
        if (z9) {
        }
        if (this.f6735K != 2) {
        }
    }

    @Override // C0.u0
    public final int e(C1372o c1372o) {
        if (!Objects.equals(c1372o.f16970n, "application/x-media3-cues")) {
            n nVar = this.f6733I;
            nVar.getClass();
            if (!((C1073K) nVar.f1314b).e(c1372o)) {
                String str = c1372o.f16970n;
                if (!Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                    return AbstractC1341D.l(str) ? u0.A(1, 0, 0, 0) : u0.A(0, 0, 0, 0);
                }
            }
        }
        return u0.A(c1372o.f16958O == 0 ? 4 : 2, 0, 0, 0);
    }

    @Override // C0.t0
    public final boolean f() {
        C1372o c1372o = this.f6745V;
        if (c1372o != null) {
            if (Objects.equals(c1372o.f16970n, "application/x-media3-cues")) {
                a aVar = this.f6732H;
                aVar.getClass();
                if (aVar.b(this.f6746W) == Long.MIN_VALUE) {
                    try {
                        v();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.f6744U) {
                    return false;
                }
                if (this.f6743T) {
                    x1.c cVar = this.f6738N;
                    long j9 = this.f6746W;
                    if (cVar == null || cVar.d() <= 0 || cVar.b(cVar.d() - 1) <= j9) {
                        x1.c cVar2 = this.f6739O;
                        long j10 = this.f6746W;
                        if ((cVar2 == null || cVar2.d() <= 0 || cVar2.b(cVar2.d() - 1) <= j10) && this.f6737M != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        V((x0.c) message.obj);
        return true;
    }
}
