package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t3 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final u9 f8655a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8656b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8657c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t3(u9 u9Var) {
        t1.e.m(u9Var);
        this.f8655a = u9Var;
    }

    public final void b() {
        this.f8655a.g();
        this.f8655a.a().h();
        if (this.f8656b) {
            return;
        }
        this.f8655a.f().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f8657c = this.f8655a.Y().m();
        this.f8655a.b().v().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f8657c));
        this.f8656b = true;
    }

    public final void c() {
        this.f8655a.g();
        this.f8655a.a().h();
        this.f8655a.a().h();
        if (this.f8656b) {
            this.f8655a.b().v().a("Unregistering connectivity change receiver");
            this.f8656b = false;
            this.f8657c = false;
            try {
                this.f8655a.f().unregisterReceiver(this);
            } catch (IllegalArgumentException e6) {
                this.f8655a.b().r().b("Failed to unregister the network broadcast receiver", e6);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f8655a.g();
        String action = intent.getAction();
        this.f8655a.b().v().b("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean m6 = this.f8655a.Y().m();
            if (this.f8657c != m6) {
                this.f8657c = m6;
                this.f8655a.a().z(new s3(this, m6));
                return;
            }
            return;
        }
        this.f8655a.b().w().b("NetworkBroadcastReceiver received unknown action", action);
    }
}
