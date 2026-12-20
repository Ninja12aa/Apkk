package com.genexus.android.location.geolocation.provider.system;

import aa.k;
import android.content.Context;
import android.location.Location;
import h4.c;
import u3.g0;
import v5.f;
import x5.a;

/* loaded from: classes.dex */
public final class SystemLocationUpdatesService extends f implements c {

    /* renamed from: g, reason: collision with root package name */
    private final a f7759g;

    public SystemLocationUpdatesService() {
        Context i10 = g0.f34456a.i();
        k.e(i10, "Application.appContext");
        this.f7759g = new a(i10, this);
    }

    @Override // v5.f
    protected void a() {
        this.f7759g.a();
    }

    @Override // v5.f
    protected void i() {
        this.f7759g.g();
    }

    @Override // v5.f
    protected void l(h4.f fVar) {
        k.f(fVar, "locationRequest");
        this.f7759g.h(fVar);
    }

    @Override // h4.c
    public void onLocationChanged(Location location) {
        g(location);
    }
}
