package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class i extends m {

    /* renamed from: d, reason: collision with root package name */
    public final int f7444d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f7445e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f7446f;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BaseGmsClient baseGmsClient, int i6, Bundle bundle) {
        super(baseGmsClient, Boolean.TRUE);
        this.f7446f = baseGmsClient;
        this.f7444d = i6;
        this.f7445e = bundle;
    }

    @Override // com.google.android.gms.common.internal.m
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        PendingIntent pendingIntent = null;
        if (this.f7444d != 0) {
            this.f7446f.n0(1, null);
            Bundle bundle = this.f7445e;
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
            }
            f(new ConnectionResult(this.f7444d, pendingIntent));
            return;
        }
        if (!g()) {
            this.f7446f.n0(1, null);
            f(new ConnectionResult(8, null));
        }
    }

    protected abstract void f(ConnectionResult connectionResult);

    protected abstract boolean g();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.m
    public final void b() {
    }
}
