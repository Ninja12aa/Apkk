package io.flutter.plugins.googlemaps;

import W2.C0646e;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1065b implements InterfaceC1067c {

    /* renamed from: a, reason: collision with root package name */
    public final C0646e f8094a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8095b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8096c;

    public C1065b(C0646e c0646e, boolean z3, float f2) {
        this.f8094a = c0646e;
        this.f8096c = f2;
        this.f8095b = c0646e.a();
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void a(float f2) {
        C0646e c0646e = this.f8094a;
        c0646e.getClass();
        try {
            M2.s sVar = (M2.s) c0646e.f4834a;
            Parcel o6 = sVar.o();
            o6.writeFloat(f2);
            sVar.r(o6, 13);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void b(boolean z3) {
        try {
            M2.s sVar = (M2.s) this.f8094a.f4834a;
            Parcel o6 = sVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            sVar.r(o6, 19);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void c(int i6) {
        C0646e c0646e = this.f8094a;
        c0646e.getClass();
        try {
            M2.s sVar = (M2.s) c0646e.f4834a;
            Parcel o6 = sVar.o();
            o6.writeInt(i6);
            sVar.r(o6, 9);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void f(int i6) {
        C0646e c0646e = this.f8094a;
        c0646e.getClass();
        try {
            M2.s sVar = (M2.s) c0646e.f4834a;
            Parcel o6 = sVar.o();
            o6.writeInt(i6);
            sVar.r(o6, 11);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void g(float f2) {
        float f6 = f2 * this.f8096c;
        C0646e c0646e = this.f8094a;
        c0646e.getClass();
        try {
            M2.s sVar = (M2.s) c0646e.f4834a;
            Parcel o6 = sVar.o();
            o6.writeFloat(f6);
            sVar.r(o6, 7);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c
    public final void m(double d6) {
        C0646e c0646e = this.f8094a;
        c0646e.getClass();
        try {
            M2.s sVar = (M2.s) c0646e.f4834a;
            Parcel o6 = sVar.o();
            o6.writeDouble(d6);
            sVar.r(o6, 5);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c
    public final void n(LatLng latLng) {
        try {
            M2.s sVar = (M2.s) this.f8094a.f4834a;
            Parcel o6 = sVar.o();
            M2.o.c(o6, latLng);
            sVar.r(o6, 3);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1067c, io.flutter.plugins.googlemaps.E0
    public final void setVisible(boolean z3) {
        C0646e c0646e = this.f8094a;
        c0646e.getClass();
        try {
            M2.s sVar = (M2.s) c0646e.f4834a;
            Parcel o6 = sVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            sVar.r(o6, 15);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
