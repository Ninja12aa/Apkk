package com.google.android.gms.maps;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.internal.MapLifecycleDelegate;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class g implements MapLifecycleDelegate {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f7872a;

    /* renamed from: b, reason: collision with root package name */
    private final IMapViewDelegate f7873b;

    /* renamed from: c, reason: collision with root package name */
    private View f7874c;

    public g(ViewGroup viewGroup, IMapViewDelegate iMapViewDelegate) {
        this.f7873b = (IMapViewDelegate) t1.e.m(iMapViewDelegate);
        this.f7872a = (ViewGroup) t1.e.m(viewGroup);
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void a() {
        try {
            this.f7873b.a();
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void b(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            o2.h.b(bundle, bundle2);
            this.f7873b.b(bundle2);
            o2.h.b(bundle2, bundle);
            this.f7874c = (View) com.google.android.gms.dynamic.b.E0(this.f7873b.l0());
            this.f7872a.removeAllViews();
            this.f7872a.addView(this.f7874c);
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }

    public final void c(OnMapReadyCallback onMapReadyCallback) {
        try {
            this.f7873b.d0(new f(this, onMapReadyCallback));
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onDestroy() {
        try {
            this.f7873b.onDestroy();
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onLowMemory() {
        try {
            this.f7873b.onLowMemory();
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }
}
