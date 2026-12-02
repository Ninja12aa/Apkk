package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.tasks.OnCompleteListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p0 implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    private final b f7261a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7262b;

    /* renamed from: c, reason: collision with root package name */
    private final r1.b f7263c;

    /* renamed from: d, reason: collision with root package name */
    private final long f7264d;

    /* renamed from: e, reason: collision with root package name */
    private final long f7265e;

    p0(b bVar, int i6, r1.b bVar2, long j6, long j7, String str, String str2) {
        this.f7261a = bVar;
        this.f7262b = i6;
        this.f7263c = bVar2;
        this.f7264d = j6;
        this.f7265e = j7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p0 b(b bVar, int i6, r1.b bVar2) {
        boolean z6;
        long j6;
        if (!bVar.d()) {
            return null;
        }
        RootTelemetryConfiguration a7 = t1.f.b().a();
        if (a7 != null) {
            if (!a7.v0()) {
                return null;
            }
            z6 = a7.w0();
            k0 s6 = bVar.s(bVar2);
            if (s6 != null) {
                if (!(s6.r() instanceof BaseGmsClient)) {
                    return null;
                }
                BaseGmsClient baseGmsClient = (BaseGmsClient) s6.r();
                if (baseGmsClient.O() && !baseGmsClient.g()) {
                    ConnectionTelemetryConfiguration c7 = c(s6, baseGmsClient, i6);
                    if (c7 == null) {
                        return null;
                    }
                    s6.C();
                    z6 = c7.x0();
                }
            }
        } else {
            z6 = true;
        }
        long j7 = 0;
        if (z6) {
            j6 = System.currentTimeMillis();
        } else {
            j6 = 0;
        }
        if (z6) {
            j7 = SystemClock.elapsedRealtime();
        }
        return new p0(bVar, i6, bVar2, j6, j7, null, null);
    }

    private static ConnectionTelemetryConfiguration c(k0 k0Var, BaseGmsClient baseGmsClient, int i6) {
        int[] u02;
        int[] v02;
        ConnectionTelemetryConfiguration M = baseGmsClient.M();
        if (M == null || !M.w0() || ((u02 = M.u0()) != null ? !a2.b.b(u02, i6) : !((v02 = M.v0()) == null || !a2.b.b(v02, i6))) || k0Var.p() >= M.t0()) {
            return null;
        }
        return M;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void a(com.google.android.gms.tasks.c cVar) {
        k0 s6;
        boolean z6;
        int i6;
        int i7;
        int i8;
        int t02;
        int i9;
        long j6;
        long j7;
        if (this.f7261a.d()) {
            RootTelemetryConfiguration a7 = t1.f.b().a();
            if ((a7 == null || a7.v0()) && (s6 = this.f7261a.s(this.f7263c)) != null && (s6.r() instanceof BaseGmsClient)) {
                BaseGmsClient baseGmsClient = (BaseGmsClient) s6.r();
                boolean z7 = true;
                int i10 = 0;
                if (this.f7264d > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int E = baseGmsClient.E();
                int i11 = 100;
                if (a7 != null) {
                    z6 &= a7.w0();
                    int t03 = a7.t0();
                    int u02 = a7.u0();
                    i6 = a7.x0();
                    if (baseGmsClient.O() && !baseGmsClient.g()) {
                        ConnectionTelemetryConfiguration c7 = c(s6, baseGmsClient, this.f7262b);
                        if (c7 != null) {
                            if (!c7.x0() || this.f7264d <= 0) {
                                z7 = false;
                            }
                            u02 = c7.t0();
                            z6 = z7;
                        } else {
                            return;
                        }
                    }
                    i8 = t03;
                    i7 = u02;
                } else {
                    i6 = 0;
                    i7 = 100;
                    i8 = 5000;
                }
                b bVar = this.f7261a;
                int i12 = -1;
                if (cVar.n()) {
                    t02 = 0;
                } else {
                    if (!cVar.l()) {
                        Exception i13 = cVar.i();
                        if (i13 instanceof q1.a) {
                            Status a8 = ((q1.a) i13).a();
                            i11 = a8.u0();
                            ConnectionResult t04 = a8.t0();
                            if (t04 != null) {
                                t02 = t04.t0();
                                i10 = i11;
                            }
                        } else {
                            i10 = 101;
                            t02 = -1;
                        }
                    }
                    i10 = i11;
                    t02 = -1;
                }
                if (z6) {
                    long j8 = this.f7264d;
                    long currentTimeMillis = System.currentTimeMillis();
                    i9 = i7;
                    i12 = (int) (SystemClock.elapsedRealtime() - this.f7265e);
                    j6 = j8;
                    j7 = currentTimeMillis;
                } else {
                    i9 = i7;
                    j6 = 0;
                    j7 = 0;
                }
                bVar.B(new MethodInvocation(this.f7262b, i10, t02, j6, j7, null, null, E, i12), i6, i8, i9);
            }
        }
    }
}
