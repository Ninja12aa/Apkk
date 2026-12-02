package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h extends com.google.android.gms.dynamic.a {

    /* renamed from: e, reason: collision with root package name */
    private final ViewGroup f7875e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f7876f;

    /* renamed from: g, reason: collision with root package name */
    protected OnDelegateCreatedListener f7877g;

    /* renamed from: h, reason: collision with root package name */
    private final GoogleMapOptions f7878h;

    /* renamed from: i, reason: collision with root package name */
    private final List f7879i = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.f7875e = viewGroup;
        this.f7876f = context;
        this.f7878h = googleMapOptions;
    }

    @Override // com.google.android.gms.dynamic.a
    protected final void a(OnDelegateCreatedListener onDelegateCreatedListener) {
        this.f7877g = onDelegateCreatedListener;
        o();
    }

    public final void n(OnMapReadyCallback onMapReadyCallback) {
        if (b() != null) {
            ((g) b()).c(onMapReadyCallback);
        } else {
            this.f7879i.add(onMapReadyCallback);
        }
    }

    public final void o() {
        if (this.f7877g != null && b() == null) {
            try {
                a.a(this.f7876f);
                IMapViewDelegate a02 = o2.i.a(this.f7876f, null).a0(com.google.android.gms.dynamic.b.F0(this.f7876f), this.f7878h);
                if (a02 != null) {
                    this.f7877g.a(new g(this.f7875e, a02));
                    Iterator it = this.f7879i.iterator();
                    while (it.hasNext()) {
                        ((g) b()).c((OnMapReadyCallback) it.next());
                    }
                    this.f7879i.clear();
                }
            } catch (RemoteException e6) {
                throw new p2.d(e6);
            } catch (p1.d unused) {
            }
        }
    }
}
