package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l implements zabf {

    /* renamed from: a, reason: collision with root package name */
    private final e0 f7240a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7241b = false;

    public l(e0 e0Var) {
        this.f7240a = e0Var;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void b() {
        if (this.f7241b) {
            this.f7241b = false;
            this.f7240a.k(new k(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void d(int i6) {
        this.f7240a.j(null);
        this.f7240a.f7203r.b(i6, this.f7241b);
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean f() {
        if (this.f7241b) {
            return false;
        }
        Set set = this.f7240a.f7202q.f7156w;
        if (set != null && !set.isEmpty()) {
            this.f7241b = true;
            Iterator it = set.iterator();
            if (!it.hasNext()) {
                return false;
            }
            android.support.v4.media.session.a.a(it.next());
            throw null;
        }
        this.f7240a.j(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final a g(a aVar) {
        try {
            this.f7240a.f7202q.f7157x.a(aVar);
            b0 b0Var = this.f7240a.f7202q;
            Api.Client client = (Api.Client) b0Var.f7148o.get(aVar.s());
            t1.e.n(client, "Appropriate Api was not requested.");
            if (!client.a() && this.f7240a.f7195j.containsKey(aVar.s())) {
                aVar.a(new Status(17));
                return aVar;
            }
            aVar.u(client);
            return aVar;
        } catch (DeadObjectException unused) {
            this.f7240a.k(new j(this, this));
            return aVar;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void e() {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void c(ConnectionResult connectionResult, Api api, boolean z6) {
    }
}
