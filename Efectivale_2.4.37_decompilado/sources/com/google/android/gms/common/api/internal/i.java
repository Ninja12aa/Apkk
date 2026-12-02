package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i extends e1 {

    /* renamed from: i, reason: collision with root package name */
    private final k.b f7220i;

    /* renamed from: j, reason: collision with root package name */
    private final b f7221j;

    i(LifecycleFragment lifecycleFragment, b bVar, com.google.android.gms.common.a aVar) {
        super(lifecycleFragment, aVar);
        this.f7220i = new k.b();
        this.f7221j = bVar;
        this.f7106b.b("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, b bVar, r1.b bVar2) {
        LifecycleFragment c7 = LifecycleCallback.c(activity);
        i iVar = (i) c7.c("ConnectionlessLifecycleHelper", i.class);
        if (iVar == null) {
            iVar = new i(c7, bVar, com.google.android.gms.common.a.p());
        }
        t1.e.n(bVar2, "ApiKey cannot be null");
        iVar.f7220i.add(bVar2);
        bVar.a(iVar);
    }

    private final void v() {
        if (!this.f7220i.isEmpty()) {
            this.f7221j.a(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.e1, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.e1, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.f7221j.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.e1
    protected final void m(ConnectionResult connectionResult, int i6) {
        this.f7221j.C(connectionResult, i6);
    }

    @Override // com.google.android.gms.common.api.internal.e1
    protected final void n() {
        this.f7221j.D();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final k.b t() {
        return this.f7220i;
    }
}
