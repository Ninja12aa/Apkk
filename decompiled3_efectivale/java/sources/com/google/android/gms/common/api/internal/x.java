package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class x implements zabf {

    /* renamed from: a, reason: collision with root package name */
    private final e0 f7310a;

    public x(e0 e0Var) {
        this.f7310a = e0Var;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void b() {
        this.f7310a.i();
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void e() {
        Iterator it = this.f7310a.f7194i.values().iterator();
        while (it.hasNext()) {
            ((Api.Client) it.next()).j();
        }
        this.f7310a.f7202q.f7149p = Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final a g(a aVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void d(int i6) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void c(ConnectionResult connectionResult, Api api, boolean z6) {
    }
}
