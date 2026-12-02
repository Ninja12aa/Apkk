package io.flutter.plugins.googlemaps;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I0 implements J0 {

    /* renamed from: H, reason: collision with root package name */
    public final W2.z f8043H;

    public I0(W2.z zVar) {
        this.f8043H = zVar;
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public final void a(float f2) {
        W2.z zVar = this.f8043H;
        zVar.getClass();
        try {
            M2.j jVar = (M2.j) zVar.f4922a;
            Parcel o6 = jVar.o();
            o6.writeFloat(f2);
            jVar.r(o6, 4);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public final void b(float f2) {
        W2.z zVar = this.f8043H;
        zVar.getClass();
        try {
            M2.j jVar = (M2.j) zVar.f4922a;
            Parcel o6 = jVar.o();
            o6.writeFloat(f2);
            jVar.r(o6, 12);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public final void e(boolean z3) {
        W2.z zVar = this.f8043H;
        zVar.getClass();
        try {
            M2.j jVar = (M2.j) zVar.f4922a;
            Parcel o6 = jVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            jVar.r(o6, 10);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public final void setVisible(boolean z3) {
        W2.z zVar = this.f8043H;
        zVar.getClass();
        try {
            M2.j jVar = (M2.j) zVar.f4922a;
            Parcel o6 = jVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            jVar.r(o6, 6);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
