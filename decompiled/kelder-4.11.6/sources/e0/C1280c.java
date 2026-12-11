package e0;

import D.W0;
import F2.C;
import android.content.SharedPreferences;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import g3.C1366g0;
import g3.C1396q0;
import g3.N1;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: e0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1280c {

    /* renamed from: a, reason: collision with root package name */
    public long f8518a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8519b;

    /* renamed from: c, reason: collision with root package name */
    public Serializable f8520c;

    /* renamed from: d, reason: collision with root package name */
    public Serializable f8521d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f8522e;

    public /* synthetic */ C1280c(C1366g0 c1366g0, long j) {
        Objects.requireNonNull(c1366g0);
        this.f8522e = c1366g0;
        C.e("health_monitor");
        C.a(j > 0);
        this.f8519b = "health_monitor:start";
        this.f8520c = "health_monitor:count";
        this.f8521d = "health_monitor:value";
        this.f8518a = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0080, code lost:
    
        if (r2 < java.lang.Math.max(0, ((java.lang.Integer) g3.G.j.a(null)).intValue())) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r2 >= java.lang.Math.max(0, ((java.lang.Integer) g3.G.j.a(null)).intValue())) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(long r11, com.google.android.gms.internal.measurement.C1005y4 r13) {
        /*
            r10 = this;
            java.io.Serializable r0 = r10.f8521d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto Ld
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f8521d = r0
        Ld:
            java.io.Serializable r0 = r10.f8520c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L1a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f8520c = r0
        L1a:
            java.io.Serializable r0 = r10.f8521d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L47
            java.io.Serializable r0 = r10.f8521d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.y4 r0 = (com.google.android.gms.internal.measurement.C1005y4) r0
            long r2 = r0.A()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            r6 = 60
            long r2 = r2 / r6
            long r2 = r2 / r6
            long r8 = r13.A()
            long r8 = r8 / r4
            long r8 = r8 / r6
            long r8 = r8 / r6
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 == 0) goto L47
            goto Ld4
        L47:
            long r2 = r10.f8518a
            int r0 = r13.m()
            long r4 = (long) r0
            long r2 = r2 + r4
            java.lang.Object r0 = r10.f8522e
            g3.N1 r0 = (g3.N1) r0
            g3.g r4 = r0.e0()
            g3.F r5 = g3.G.f9107Y0
            r6 = 0
            boolean r4 = r4.N(r6, r5)
            if (r4 == 0) goto L83
            java.io.Serializable r4 = r10.f8521d
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L9c
            r0.e0()
            g3.F r4 = g3.G.j
            java.lang.Object r4 = r4.a(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = java.lang.Math.max(r1, r4)
            long r4 = (long) r4
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto Ld4
            goto L9c
        L83:
            r0.e0()
            g3.F r4 = g3.G.j
            java.lang.Object r4 = r4.a(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = java.lang.Math.max(r1, r4)
            long r4 = (long) r4
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L9c
            goto Ld4
        L9c:
            r10.f8518a = r2
            java.io.Serializable r2 = r10.f8521d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r13)
            java.io.Serializable r13 = r10.f8520c
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r13.add(r11)
            java.lang.Object r11 = r10.f8519b
            com.google.android.gms.internal.measurement.G4 r11 = (com.google.android.gms.internal.measurement.G4) r11
            if (r11 != 0) goto Lb7
            goto Lbb
        Lb7:
            java.lang.String r6 = r11.t()
        Lbb:
            java.io.Serializable r11 = r10.f8521d
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            int r11 = r11.size()
            g3.g r12 = r0.e0()
            g3.F r13 = g3.G.f9139k
            int r12 = r12.L(r6, r13)
            r13 = 1
            int r12 = java.lang.Math.max(r13, r12)
            if (r11 < r12) goto Ld5
        Ld4:
            return r1
        Ld5:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C1280c.a(long, com.google.android.gms.internal.measurement.y4):boolean");
    }

    public void b() {
        C1366g0 c1366g0 = (C1366g0) this.f8522e;
        c1366g0.C();
        ((C1396q0) c1366g0.f2277S).f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = c1366g0.G().edit();
        edit.remove((String) this.f8520c);
        edit.remove((String) this.f8521d);
        edit.putLong((String) this.f8519b, currentTimeMillis);
        edit.apply();
    }

    public /* synthetic */ C1280c(N1 n12) {
        Objects.requireNonNull(n12);
        this.f8522e = n12;
    }

    public C1280c(I3.a aVar, W0 w02, CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.f8518a = -1L;
        this.f8519b = aVar;
        this.f8520c = w02;
        this.f8522e = cameraUseInconsistentTimebaseQuirk;
    }
}
