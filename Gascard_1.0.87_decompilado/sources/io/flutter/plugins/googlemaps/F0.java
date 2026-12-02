package io.flutter.plugins.googlemaps;

import W2.C0645d;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F0 implements G0 {

    /* renamed from: a, reason: collision with root package name */
    public final W2.s f8024a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8025b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8026c;

    public F0(W2.s sVar, boolean z3, float f2) {
        this.f8024a = sVar;
        this.f8026c = f2;
        this.f8025b = sVar.a();
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void a(float f2) {
        W2.s sVar = this.f8024a;
        sVar.getClass();
        try {
            M2.g gVar = (M2.g) sVar.f4898a;
            Parcel o6 = gVar.o();
            o6.writeFloat(f2);
            gVar.r(o6, 9);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void b(boolean z3) {
        try {
            M2.g gVar = (M2.g) this.f8024a.f4898a;
            Parcel o6 = gVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            gVar.r(o6, 17);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void d(boolean z3) {
        W2.s sVar = this.f8024a;
        sVar.getClass();
        try {
            M2.g gVar = (M2.g) sVar.f4898a;
            Parcel o6 = gVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            gVar.r(o6, 13);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void e(ArrayList arrayList) {
        try {
            M2.g gVar = (M2.g) this.f8024a.f4898a;
            Parcel o6 = gVar.o();
            o6.writeTypedList(arrayList);
            gVar.r(o6, 3);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void h(C0645d c0645d) {
        try {
            M2.g gVar = (M2.g) this.f8024a.f4898a;
            Parcel o6 = gVar.o();
            M2.o.c(o6, c0645d);
            gVar.r(o6, 19);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void i(int i6) {
        W2.s sVar = this.f8024a;
        sVar.getClass();
        try {
            M2.g gVar = (M2.g) sVar.f4898a;
            Parcel o6 = gVar.o();
            o6.writeInt(i6);
            gVar.r(o6, 23);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void j(float f2) {
        float f6 = f2 * this.f8026c;
        W2.s sVar = this.f8024a;
        sVar.getClass();
        try {
            M2.g gVar = (M2.g) sVar.f4898a;
            Parcel o6 = gVar.o();
            o6.writeFloat(f6);
            gVar.r(o6, 5);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void k(ArrayList arrayList) {
        try {
            M2.g gVar = (M2.g) this.f8024a.f4898a;
            Parcel o6 = gVar.o();
            o6.writeTypedList(arrayList);
            gVar.r(o6, 25);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void o(int i6) {
        W2.s sVar = this.f8024a;
        sVar.getClass();
        try {
            M2.g gVar = (M2.g) sVar.f4898a;
            Parcel o6 = gVar.o();
            o6.writeInt(i6);
            gVar.r(o6, 7);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void p(C0645d c0645d) {
        try {
            M2.g gVar = (M2.g) this.f8024a.f4898a;
            Parcel o6 = gVar.o();
            M2.o.c(o6, c0645d);
            gVar.r(o6, 21);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.G0
    public final void setVisible(boolean z3) {
        W2.s sVar = this.f8024a;
        sVar.getClass();
        try {
            M2.g gVar = (M2.g) sVar.f4898a;
            Parcel o6 = gVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            gVar.r(o6, 11);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
