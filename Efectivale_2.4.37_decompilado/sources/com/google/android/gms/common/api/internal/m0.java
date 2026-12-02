package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class m0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f7245b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n0 f7246e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(n0 n0Var, ConnectionResult connectionResult) {
        this.f7246e = n0Var;
        this.f7245b = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        r1.b bVar;
        Api.Client client;
        Api.Client client2;
        Api.Client client3;
        Api.Client client4;
        n0 n0Var = this.f7246e;
        map = n0Var.f7255f.f7129j;
        bVar = n0Var.f7251b;
        k0 k0Var = (k0) map.get(bVar);
        if (k0Var == null) {
            return;
        }
        if (this.f7245b.x0()) {
            this.f7246e.f7254e = true;
            client = this.f7246e.f7250a;
            if (client.t()) {
                this.f7246e.h();
                return;
            }
            try {
                n0 n0Var2 = this.f7246e;
                client3 = n0Var2.f7250a;
                client4 = n0Var2.f7250a;
                client3.e(null, client4.d());
                return;
            } catch (SecurityException e6) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e6);
                client2 = this.f7246e.f7250a;
                client2.f("Failed to get service from broker.");
                k0Var.D(new ConnectionResult(10), null);
                return;
            }
        }
        k0Var.D(this.f7245b, null);
    }
}
