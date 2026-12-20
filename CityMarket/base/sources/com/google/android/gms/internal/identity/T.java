package com.google.android.gms.internal.identity;

import N5.f;
import N5.x;
import W5.C1246k;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p080f0.h;
import p227o5.C3127d;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p275r5.AbstractC3239h;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T extends AbstractC3239h {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final h f17191G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final h f17192H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final h f17193I;

    public T(Context context, Looper looper, C3236e c3236e, InterfaceC3189e interfaceC3189e, InterfaceC3207n interfaceC3207n) {
        super(context, looper, 23, c3236e, interfaceC3189e, interfaceC3207n);
        this.f17191G = new h();
        this.f17192H = new h();
        this.f17193I = new h();
        new h();
    }

    @Override // p275r5.AbstractC3234c
    public final String A() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // p275r5.AbstractC3234c
    public final void C(int i10) {
        super.C(i10);
        synchronized (this.f17191G) {
            this.f17191G.clear();
        }
        synchronized (this.f17192H) {
            this.f17192H.clear();
        }
        synchronized (this.f17193I) {
            this.f17193I.clear();
        }
    }

    @Override // p275r5.AbstractC3234c
    public final boolean D() {
        return true;
    }

    public final boolean G(C3127d c3127d) {
        C3127d c3127d2;
        C3127d[] c3127dArrM = m();
        if (c3127dArrM != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= c3127dArrM.length) {
                    c3127d2 = null;
                    break;
                }
                c3127d2 = c3127dArrM[i10];
                if (c3127d.f33895a.equals(c3127d2.f33895a)) {
                    break;
                }
                i10++;
            }
            if (c3127d2 != null && c3127d2.t() >= c3127d.t()) {
                return true;
            }
        }
        return false;
    }

    public final void H(f fVar, C1246k c1246k) {
        if (G(x.f5055b)) {
            ((w0) y()).T(fVar, new V(4, null, new H(c1246k), null, null));
        } else if (G(x.f5054a)) {
            ((w0) y()).i0(fVar, new H(c1246k));
        } else {
            c1246k.b(((w0) y()).zzs());
        }
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 11717000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof w0 ? (w0) iInterfaceQueryLocalInterface : new v0(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return x.f5057d;
    }

    @Override // p275r5.AbstractC3234c
    public final String z() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }
}
