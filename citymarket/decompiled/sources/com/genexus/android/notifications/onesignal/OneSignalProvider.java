package com.genexus.android.notifications.onesignal;

import a3.a;
import android.content.Context;
import com.onesignal.OSSubscriptionState;
import com.onesignal.c3;
import com.onesignal.d3;
import com.onesignal.h1;
import com.onesignal.w3;
import e3.z;
import h6.b;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class OneSignalProvider extends b implements c3 {

    /* renamed from: c, reason: collision with root package name */
    private boolean f7761c = false;

    /* renamed from: d, reason: collision with root package name */
    private OSSubscriptionState f7762d = null;

    private boolean m() {
        String h10 = h();
        String i10 = i();
        g0.f34465j.b("OneSignalProvider User:" + h10);
        g0.f34465j.b("OneSignalProvider RegistrationId:" + i10);
        if (h10 == null || i10 == null) {
            return false;
        }
        k();
        return true;
    }

    private boolean n(OSSubscriptionState oSSubscriptionState, OSSubscriptionState oSSubscriptionState2) {
        return (!oSSubscriptionState.f() && oSSubscriptionState2.f()) || (!v.d(oSSubscriptionState.d()) && v.d(oSSubscriptionState2.d()));
    }

    private void o() {
        if (this.f7761c) {
            return;
        }
        this.f7761c = true;
        w3.z(this);
    }

    @Override // h6.b, h6.d
    public void a(Context context, z zVar) {
        super.a(context, zVar);
        if (g0.f34465j.s(0) == 4 && a.f429a.d()) {
            w3.H1(w3.w.DEBUG, w3.w.NONE);
        }
    }

    @Override // h6.d
    public void d() {
        if (m()) {
            return;
        }
        g0.f34465j.b("OneSignalProvider Could not register now, subscribe for modifications");
        o();
    }

    @Override // h6.d
    public String getId() {
        return "OneSignal";
    }

    @Override // h6.b
    protected String h() {
        OSSubscriptionState oSSubscriptionState = this.f7762d;
        if (oSSubscriptionState != null) {
            return oSSubscriptionState.c();
        }
        h1 Y = w3.Y();
        if (Y == null) {
            return null;
        }
        return Y.a();
    }

    @Override // h6.b
    protected String i() {
        OSSubscriptionState oSSubscriptionState = this.f7762d;
        if (oSSubscriptionState != null) {
            return oSSubscriptionState.d();
        }
        h1 Y = w3.Y();
        if (Y == null) {
            return null;
        }
        return Y.b();
    }

    public void onOSSubscriptionChanged(d3 d3Var) {
        if (n(d3Var.a(), d3Var.b())) {
            g0.f34465j.g("OneSignalProvider You've successfully subscribed to push notifications!");
            this.f7762d = d3Var.b();
            m();
        }
        g0.f34465j.b("onOSPermissionChanged: " + d3Var);
    }
}
