package io.flutter.plugins.googlemaps;

import W2.C0643b;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1088o implements InterfaceC1089p {

    /* renamed from: H, reason: collision with root package name */
    public final W2.j f8230H;

    /* renamed from: L, reason: collision with root package name */
    public final String f8231L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f8232M;

    public C1088o(W2.j jVar, boolean z3) {
        this.f8230H = jVar;
        this.f8231L = jVar.b();
        this.f8232M = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void a(float f2) {
        W2.j jVar = this.f8230H;
        jVar.getClass();
        try {
            M2.v vVar = (M2.v) jVar.f4848a;
            Parcel o6 = vVar.o();
            o6.writeFloat(f2);
            vVar.r(o6, 13);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void b(float f2) {
        W2.j jVar = this.f8230H;
        jVar.getClass();
        try {
            M2.v vVar = (M2.v) jVar.f4848a;
            Parcel o6 = vVar.o();
            o6.writeFloat(f2);
            vVar.r(o6, 17);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void g(boolean z3) {
        W2.j jVar = this.f8230H;
        jVar.getClass();
        try {
            M2.v vVar = (M2.v) jVar.f4848a;
            Parcel o6 = vVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            vVar.r(o6, 22);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void h(LatLng latLng, Float f2, Float f6) {
        M2.x xVar = this.f8230H.f4848a;
        try {
            M2.v vVar = (M2.v) xVar;
            Parcel o6 = vVar.o();
            M2.o.c(o6, latLng);
            vVar.r(o6, 3);
            if (f6 == null) {
                float floatValue = f2.floatValue();
                try {
                    M2.v vVar2 = (M2.v) xVar;
                    Parcel o7 = vVar2.o();
                    o7.writeFloat(floatValue);
                    vVar2.r(o7, 5);
                    return;
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
            float floatValue2 = f2.floatValue();
            float floatValue3 = f6.floatValue();
            try {
                M2.v vVar3 = (M2.v) xVar;
                Parcel o8 = vVar3.o();
                o8.writeFloat(floatValue2);
                o8.writeFloat(floatValue3);
                vVar3.r(o8, 6);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void l(LatLngBounds latLngBounds) {
        try {
            M2.v vVar = (M2.v) this.f8230H.f4848a;
            Parcel o6 = vVar.o();
            M2.o.c(o6, latLngBounds);
            vVar.r(o6, 9);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void m(C0643b c0643b) {
        W2.j jVar = this.f8230H;
        try {
            F2.a aVar = c0643b.f4829a;
            M2.v vVar = (M2.v) jVar.f4848a;
            Parcel o6 = vVar.o();
            M2.o.d(o6, aVar);
            vVar.r(o6, 21);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void o(float f2) {
        W2.j jVar = this.f8230H;
        jVar.getClass();
        try {
            M2.v vVar = (M2.v) jVar.f4848a;
            Parcel o6 = vVar.o();
            o6.writeFloat(f2);
            vVar.r(o6, 11);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void setVisible(boolean z3) {
        W2.j jVar = this.f8230H;
        jVar.getClass();
        try {
            M2.v vVar = (M2.v) jVar.f4848a;
            Parcel o6 = vVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            vVar.r(o6, 15);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public final void c(float f2, float f6) {
    }
}
