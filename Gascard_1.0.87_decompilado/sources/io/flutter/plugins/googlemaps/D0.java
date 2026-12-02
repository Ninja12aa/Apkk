package io.flutter.plugins.googlemaps;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D0 implements E0 {

    /* renamed from: a, reason: collision with root package name */
    public final W2.q f8018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8019b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8020c;

    public D0(W2.q qVar, boolean z3, float f2) {
        this.f8018a = qVar;
        this.f8020c = f2;
        this.f8019b = qVar.a();
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void a(float f2) {
        W2.q qVar = this.f8018a;
        qVar.getClass();
        try {
            M2.d dVar = (M2.d) qVar.f4886a;
            Parcel o6 = dVar.o();
            o6.writeFloat(f2);
            dVar.r(o6, 13);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void b(boolean z3) {
        try {
            M2.d dVar = (M2.d) this.f8018a.f4886a;
            Parcel o6 = dVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            dVar.r(o6, 21);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void c(int i6) {
        W2.q qVar = this.f8018a;
        qVar.getClass();
        try {
            M2.d dVar = (M2.d) qVar.f4886a;
            Parcel o6 = dVar.o();
            o6.writeInt(i6);
            dVar.r(o6, 9);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void d(boolean z3) {
        W2.q qVar = this.f8018a;
        qVar.getClass();
        try {
            M2.d dVar = (M2.d) qVar.f4886a;
            Parcel o6 = dVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            dVar.r(o6, 17);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void e(ArrayList arrayList) {
        try {
            M2.d dVar = (M2.d) this.f8018a.f4886a;
            Parcel o6 = dVar.o();
            o6.writeTypedList(arrayList);
            dVar.r(o6, 3);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void f(int i6) {
        W2.q qVar = this.f8018a;
        qVar.getClass();
        try {
            M2.d dVar = (M2.d) qVar.f4886a;
            Parcel o6 = dVar.o();
            o6.writeInt(i6);
            dVar.r(o6, 11);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void g(float f2) {
        float f6 = f2 * this.f8020c;
        W2.q qVar = this.f8018a;
        qVar.getClass();
        try {
            M2.d dVar = (M2.d) qVar.f4886a;
            Parcel o6 = dVar.o();
            o6.writeFloat(f6);
            dVar.r(o6, 7);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void l(ArrayList arrayList) {
        try {
            M2.d dVar = (M2.d) this.f8018a.f4886a;
            Parcel o6 = dVar.o();
            o6.writeList(arrayList);
            dVar.r(o6, 5);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.E0
    public final void setVisible(boolean z3) {
        W2.q qVar = this.f8018a;
        qVar.getClass();
        try {
            M2.d dVar = (M2.d) qVar.f4886a;
            Parcel o6 = dVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            dVar.r(o6, 15);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
