package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d1 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final b1 f7173b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ e1 f7174e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1(e1 e1Var, b1 b1Var) {
        this.f7174e = e1Var;
        this.f7173b = b1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f7174e.f7204e) {
            return;
        }
        ConnectionResult b7 = this.f7173b.b();
        if (b7.w0()) {
            e1 e1Var = this.f7174e;
            e1Var.f7106b.startActivityForResult(GoogleApiActivity.a(e1Var.b(), (PendingIntent) t1.e.m(b7.v0()), this.f7173b.a(), false), 1);
            return;
        }
        e1 e1Var2 = this.f7174e;
        if (e1Var2.f7207h.d(e1Var2.b(), b7.t0(), null) != null) {
            e1 e1Var3 = this.f7174e;
            e1Var3.f7207h.y(e1Var3.b(), this.f7174e.f7106b, b7.t0(), 2, this.f7174e);
        } else {
            if (b7.t0() != 18) {
                this.f7174e.l(b7, this.f7173b.a());
                return;
            }
            e1 e1Var4 = this.f7174e;
            Dialog t6 = e1Var4.f7207h.t(e1Var4.b(), this.f7174e);
            e1 e1Var5 = this.f7174e;
            e1Var5.f7207h.u(e1Var5.b().getApplicationContext(), new c1(this, t6));
        }
    }
}
