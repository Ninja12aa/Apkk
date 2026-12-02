package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n8 extends x3 {

    /* renamed from: c, reason: collision with root package name */
    private final m8 f8488c;

    /* renamed from: d, reason: collision with root package name */
    private zzee f8489d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Boolean f8490e;

    /* renamed from: f, reason: collision with root package name */
    private final o f8491f;

    /* renamed from: g, reason: collision with root package name */
    private final e9 f8492g;

    /* renamed from: h, reason: collision with root package name */
    private final List f8493h;

    /* renamed from: i, reason: collision with root package name */
    private final o f8494i;

    /* JADX INFO: Access modifiers changed from: protected */
    public n8(v4 v4Var) {
        super(v4Var);
        this.f8493h = new ArrayList();
        this.f8492g = new e9(v4Var.c());
        this.f8488c = new m8(this);
        this.f8491f = new x7(this, v4Var);
        this.f8494i = new z7(this, v4Var);
    }

    private final zzq C(boolean z6) {
        Pair a7;
        this.f8546a.d();
        e3 B = this.f8546a.B();
        String str = null;
        if (z6) {
            m3 b7 = this.f8546a.b();
            if (b7.f8546a.F().f8116d != null && (a7 = b7.f8546a.F().f8116d.a()) != null && a7 != b4.f8114x) {
                str = String.valueOf(a7.second) + ":" + ((String) a7.first);
            }
        }
        return B.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.f8546a.b().v().b("Processing queued up service tasks", Integer.valueOf(this.f8493h.size()));
        Iterator it = this.f8493h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e6) {
                this.f8546a.b().r().b("Task exception while flushing queue", e6);
            }
        }
        this.f8493h.clear();
        this.f8494i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.f8492g.b();
        o oVar = this.f8491f;
        this.f8546a.z();
        oVar.d(((Long) b3.K.a(null)).longValue());
    }

    private final void F(Runnable runnable) {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.f8493h.size();
        this.f8546a.z();
        if (size >= 1000) {
            this.f8546a.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.f8493h.add(runnable);
        this.f8494i.d(RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
        P();
    }

    private final boolean G() {
        this.f8546a.d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void M(n8 n8Var, ComponentName componentName) {
        n8Var.h();
        if (n8Var.f8489d != null) {
            n8Var.f8489d = null;
            n8Var.f8546a.b().v().b("Disconnected from device MeasurementService", componentName);
            n8Var.h();
            n8Var.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean A() {
        h();
        i();
        if (!B() || this.f8546a.N().o0() >= ((Integer) b3.f8077h0.a(null)).intValue()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B() {
        Boolean valueOf;
        h();
        i();
        if (this.f8490e == null) {
            h();
            i();
            b4 F = this.f8546a.F();
            F.h();
            boolean z6 = false;
            if (!F.o().contains("use_service")) {
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(F.o().getBoolean("use_service", false));
            }
            boolean z7 = true;
            if (valueOf == null || !valueOf.booleanValue()) {
                this.f8546a.d();
                if (this.f8546a.B().o() != 1) {
                    this.f8546a.b().v().a("Checking service availability");
                    int p02 = this.f8546a.N().p0(com.google.android.gms.common.d.f7322a);
                    if (p02 != 0) {
                        if (p02 != 1) {
                            if (p02 != 2) {
                                if (p02 != 3) {
                                    if (p02 != 9) {
                                        if (p02 != 18) {
                                            this.f8546a.b().w().b("Unexpected service status", Integer.valueOf(p02));
                                        } else {
                                            this.f8546a.b().w().a("Service updating");
                                        }
                                    } else {
                                        this.f8546a.b().w().a("Service invalid");
                                    }
                                } else {
                                    this.f8546a.b().w().a("Service disabled");
                                }
                                z7 = false;
                            } else {
                                this.f8546a.b().q().a("Service container out of date");
                                if (this.f8546a.N().o0() >= 17443) {
                                    if (valueOf != null) {
                                        z7 = false;
                                    }
                                    z6 = z7;
                                    z7 = false;
                                }
                            }
                        } else {
                            this.f8546a.b().v().a("Service missing");
                        }
                        if (z6 && this.f8546a.z().G()) {
                            this.f8546a.b().r().a("No way to upload. Consider using the full version of Analytics");
                        } else if (z7) {
                            b4 F2 = this.f8546a.F();
                            F2.h();
                            SharedPreferences.Editor edit = F2.o().edit();
                            edit.putBoolean("use_service", z6);
                            edit.apply();
                        }
                        z7 = z6;
                    } else {
                        this.f8546a.b().v().a("Service available");
                    }
                }
                z6 = true;
                if (z6) {
                }
                if (z7) {
                }
                z7 = z6;
            }
            this.f8490e = Boolean.valueOf(z7);
        }
        return this.f8490e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean J() {
        return this.f8490e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void O() {
        h();
        i();
        zzq C = C(true);
        this.f8546a.C().r();
        F(new t7(this, C));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void P() {
        h();
        i();
        if (!z()) {
            if (!B()) {
                if (!this.f8546a.z().G()) {
                    this.f8546a.d();
                    List<ResolveInfo> queryIntentServices = this.f8546a.f().getPackageManager().queryIntentServices(new Intent().setClassName(this.f8546a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        Intent intent = new Intent("com.google.android.gms.measurement.START");
                        Context f6 = this.f8546a.f();
                        this.f8546a.d();
                        intent.setComponent(new ComponentName(f6, "com.google.android.gms.measurement.AppMeasurementService"));
                        this.f8488c.b(intent);
                        return;
                    }
                    this.f8546a.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                    return;
                }
                return;
            }
            this.f8488c.c();
        }
    }

    public final void Q() {
        h();
        i();
        this.f8488c.d();
        try {
            z1.a.b().c(this.f8546a.f(), this.f8488c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f8489d = null;
    }

    public final void R(zzcf zzcfVar) {
        h();
        i();
        F(new s7(this, C(false), zzcfVar));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new r7(this, atomicReference, C(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void T(zzcf zzcfVar, String str, String str2) {
        h();
        i();
        F(new f8(this, str, str2, C(false), zzcfVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new e8(this, atomicReference, null, str2, str3, C(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void V(zzcf zzcfVar, String str, String str2, boolean z6) {
        h();
        i();
        F(new o7(this, str, str2, C(false), z6, zzcfVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z6) {
        h();
        i();
        F(new g8(this, atomicReference, null, str2, str3, C(false), z6));
    }

    @Override // com.google.android.gms.measurement.internal.x3
    protected final boolean n() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void o(zzaw zzawVar, String str) {
        t1.e.m(zzawVar);
        h();
        i();
        G();
        F(new c8(this, true, C(true), this.f8546a.C().v(zzawVar), zzawVar, str));
    }

    public final void p(zzcf zzcfVar, zzaw zzawVar, String str) {
        h();
        i();
        if (this.f8546a.N().p0(com.google.android.gms.common.d.f7322a) != 0) {
            this.f8546a.b().w().a("Not bundling data. Service unavailable or out of date");
            this.f8546a.N().G(zzcfVar, new byte[0]);
        } else {
            F(new y7(this, zzawVar, str, zzcfVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void q() {
        h();
        i();
        zzq C = C(false);
        G();
        this.f8546a.C().q();
        F(new q7(this, C));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r(zzee zzeeVar, AbstractSafeParcelable abstractSafeParcelable, zzq zzqVar) {
        int i6;
        h();
        i();
        G();
        this.f8546a.z();
        int i7 = 100;
        int i8 = 0;
        while (i8 < 1001 && i7 == 100) {
            ArrayList arrayList = new ArrayList();
            List p6 = this.f8546a.C().p(100);
            if (p6 != null) {
                arrayList.addAll(p6);
                i6 = p6.size();
            } else {
                i6 = 0;
            }
            if (abstractSafeParcelable != null && i6 < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i9);
                if (abstractSafeParcelable2 instanceof zzaw) {
                    try {
                        zzeeVar.N((zzaw) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e6) {
                        this.f8546a.b().r().b("Failed to send event to the service", e6);
                    }
                } else if (abstractSafeParcelable2 instanceof zzlc) {
                    try {
                        zzeeVar.X((zzlc) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e7) {
                        this.f8546a.b().r().b("Failed to send user property to the service", e7);
                    }
                } else if (abstractSafeParcelable2 instanceof zzac) {
                    try {
                        zzeeVar.o0((zzac) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e8) {
                        this.f8546a.b().r().b("Failed to send conditional user property to the service", e8);
                    }
                } else {
                    this.f8546a.b().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i8++;
            i7 = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void s(zzac zzacVar) {
        t1.e.m(zzacVar);
        h();
        i();
        this.f8546a.d();
        F(new d8(this, true, C(true), this.f8546a.C().u(zzacVar), new zzac(zzacVar), zzacVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void t(boolean z6) {
        h();
        i();
        if (z6) {
            G();
            this.f8546a.C().q();
        }
        if (A()) {
            F(new b8(this, C(false)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void u(f7 f7Var) {
        h();
        i();
        F(new v7(this, f7Var));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new w7(this, C(false), bundle));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void w() {
        h();
        i();
        F(new a8(this, C(true)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void x(zzee zzeeVar) {
        h();
        t1.e.m(zzeeVar);
        this.f8489d = zzeeVar;
        E();
        D();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void y(zzlc zzlcVar) {
        h();
        i();
        G();
        F(new p7(this, C(true), this.f8546a.C().w(zzlcVar), zzlcVar));
    }

    public final boolean z() {
        h();
        i();
        if (this.f8489d != null) {
            return true;
        }
        return false;
    }
}
