package com.onesignal;

import android.content.Context;
import com.onesignal.w3;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class h2 {

    /* renamed from: a, reason: collision with root package name */
    private final k2 f25163a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f25164b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25165c;

    h2(Context context, f2 f2Var, JSONObject jSONObject, boolean z10, boolean z11, Long l10) {
        this.f25164b = z10;
        this.f25165c = z11;
        this.f25163a = a(context, f2Var, jSONObject, l10);
    }

    private k2 a(Context context, f2 f2Var, JSONObject jSONObject, Long l10) {
        k2 k2Var = new k2(context);
        k2Var.q(jSONObject);
        k2Var.z(l10);
        k2Var.y(this.f25164b);
        k2Var.r(f2Var);
        return k2Var;
    }

    private void e(f2 f2Var) {
        this.f25163a.r(f2Var);
        if (this.f25164b) {
            j0.e(this.f25163a);
            return;
        }
        this.f25163a.p(false);
        j0.n(this.f25163a, true, false);
        w3.I0(this.f25163a);
    }

    static void h(Context context) {
        String f10 = OSUtils.f(context, "com.onesignal.NotificationServiceExtension");
        if (f10 == null) {
            w3.g1(w3.w.VERBOSE, "No class found, not setting up OSRemoteNotificationReceivedHandler");
            return;
        }
        w3.g1(w3.w.VERBOSE, "Found class: " + f10 + ", attempting to call constructor");
        try {
            Object newInstance = Class.forName(f10).newInstance();
            if ((newInstance instanceof w3.a0) && w3.f25659m == null) {
                w3.J1((w3.a0) newInstance);
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            e10.printStackTrace();
        }
    }

    public k2 b() {
        return this.f25163a;
    }

    public p2 c() {
        return new p2(this, this.f25163a.f());
    }

    public boolean d() {
        if (w3.n0().l()) {
            return this.f25163a.f().j() + ((long) this.f25163a.f().n()) > w3.z0().getCurrentTimeMillis() / 1000;
        }
        return true;
    }

    void f(f2 f2Var, f2 f2Var2) {
        if (f2Var2 == null) {
            e(f2Var);
            return;
        }
        boolean I = OSUtils.I(f2Var2.f());
        boolean d10 = d();
        if (I && d10) {
            this.f25163a.r(f2Var2);
            j0.k(this, this.f25165c);
        } else {
            e(f2Var);
        }
        if (this.f25164b) {
            OSUtils.V(100);
        }
    }

    public void g(boolean z10) {
        this.f25165c = z10;
    }

    public String toString() {
        return "OSNotificationController{notificationJob=" + this.f25163a + ", isRestoring=" + this.f25164b + ", isBackgroundLogic=" + this.f25165c + '}';
    }

    h2(k2 k2Var, boolean z10, boolean z11) {
        this.f25164b = z10;
        this.f25165c = z11;
        this.f25163a = k2Var;
    }
}
