package io.flutter.plugins.googlemaps;

import W2.C0643b;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1094v implements InterfaceC1095w {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f8282a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8283b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8284c;

    public C1094v(W2.n nVar, boolean z3) {
        this.f8282a = new WeakReference(nVar);
        this.f8284c = z3;
        this.f8283b = nVar.a();
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void a(float f2) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        nVar.i(f2);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void b(boolean z3) {
        if (((W2.n) this.f8282a.get()) == null) {
            return;
        }
        this.f8284c = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void c(float f2, float f6) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            o6.writeFloat(f2);
            o6.writeFloat(f6);
            aVar.r(o6, 19);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void d(float f2) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            o6.writeFloat(f2);
            aVar.r(o6, 25);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void e(boolean z3) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            aVar.r(o6, 9);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void f(boolean z3) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            aVar.r(o6, 20);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void g(float f2, float f6) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            o6.writeFloat(f2);
            o6.writeFloat(f6);
            aVar.r(o6, 24);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void h(float f2) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            o6.writeFloat(f2);
            aVar.r(o6, 22);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void i(LatLng latLng) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        nVar.f(latLng);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void j(C0643b c0643b) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        nVar.e(c0643b);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void k(String str, String str2) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        nVar.h(str);
        nVar.g(str2);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1095w
    public final void setVisible(boolean z3) {
        W2.n nVar = (W2.n) this.f8282a.get();
        if (nVar == null) {
            return;
        }
        try {
            M2.a aVar = (M2.a) nVar.f4866a;
            Parcel o6 = aVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            aVar.r(o6, 14);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
