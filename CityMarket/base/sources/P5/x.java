package P5;

import I5.AbstractBinderC0631c;
import I5.C0629a;
import I5.C0630b;
import I5.InterfaceC0632d;
import Q5.C1020h;
import Q5.C1026n;
import Q5.C1028p;
import Q5.C1033v;
import Q5.C1035x;
import Q5.G;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends C0629a implements InterfaceC1007b {
    public x(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // P5.InterfaceC1007b
    public final void A0(O5.s sVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, sVar);
        T3(32, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void B1(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(93, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final I5.g C2(Q5.r rVar) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, rVar);
        Parcel parcelL = l(11, parcelM3);
        I5.g gVarM3 = I5.f.M3(parcelL.readStrongBinder());
        parcelL.recycle();
        return gVarM3;
    }

    @Override // P5.InterfaceC1007b
    public final I5.m D0(C1035x c1035x) {
        I5.m kVar;
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, c1035x);
        Parcel parcelL = l(9, parcelM3);
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = I5.l.f2921e;
        if (strongBinder == null) {
            kVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
            kVar = iInterfaceQueryLocalInterface instanceof I5.m ? (I5.m) iInterfaceQueryLocalInterface : new I5.k(strongBinder);
        }
        parcelL.recycle();
        return kVar;
    }

    @Override // P5.InterfaceC1007b
    public final boolean E2() {
        Parcel parcelL = l(40, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1007b
    public final void G(O5.w wVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, wVar);
        T3(89, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void G1(O5.j jVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, jVar);
        T3(30, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void L(O5.A a10) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, a10);
        T3(96, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final float M() {
        Parcel parcelL = l(3, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // P5.InterfaceC1007b
    public final void M1(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(92, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void N3(A5.b bVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, bVar);
        T3(5, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void P3(O5.k kVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, kVar);
        T3(29, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void T1(A5.b bVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, bVar);
        T3(4, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final I5.A W2(C1020h c1020h) {
        I5.A yVar;
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, c1020h);
        Parcel parcelL = l(35, parcelM3);
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = I5.z.f2926e;
        if (strongBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
            yVar = iInterfaceQueryLocalInterface instanceof I5.A ? (I5.A) iInterfaceQueryLocalInterface : new I5.y(strongBinder);
        }
        parcelL.recycle();
        return yVar;
    }

    @Override // P5.InterfaceC1007b
    public final boolean Y0(C1028p c1028p) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, c1028p);
        Parcel parcelL = l(91, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1007b
    public final void Y1() {
        T3(94, M3());
    }

    @Override // P5.InterfaceC1007b
    public final void Z(LatLngBounds latLngBounds) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, latLngBounds);
        T3(95, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final I5.j c0(C1033v c1033v) {
        I5.j hVar;
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, c1033v);
        Parcel parcelL = l(10, parcelM3);
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = I5.i.f2920e;
        if (strongBinder == null) {
            hVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
            hVar = iInterfaceQueryLocalInterface instanceof I5.j ? (I5.j) iInterfaceQueryLocalInterface : new I5.h(strongBinder);
        }
        parcelL.recycle();
        return hVar;
    }

    @Override // P5.InterfaceC1007b
    public final void c3(O5.v vVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, vVar);
        T3(83, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void e1(O5.r rVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, rVar);
        T3(31, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void g0(O5.u uVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, uVar);
        T3(33, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void g1(O5.D d10) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, d10);
        T3(28, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final CameraPosition getCameraPosition() {
        Parcel parcelL = l(1, M3());
        CameraPosition cameraPosition = (CameraPosition) I5.u.a(parcelL, CameraPosition.CREATOR);
        parcelL.recycle();
        return cameraPosition;
    }

    @Override // P5.InterfaceC1007b
    public final void i3(O5.x xVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, xVar);
        T3(85, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final boolean isTrafficEnabled() {
        Parcel parcelL = l(17, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1007b
    public final void l3(O5.t tVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, tVar);
        T3(84, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final I5.p m0(G g10) {
        I5.p nVar;
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, g10);
        Parcel parcelL = l(13, parcelM3);
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = I5.o.f2922e;
        if (strongBinder == null) {
            nVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
            nVar = iInterfaceQueryLocalInterface instanceof I5.p ? (I5.p) iInterfaceQueryLocalInterface : new I5.n(strongBinder);
        }
        parcelL.recycle();
        return nVar;
    }

    @Override // P5.InterfaceC1007b
    public final void n1(O5.B b10) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, b10);
        T3(97, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void o0(O5.y yVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, yVar);
        T3(87, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final float p3() {
        Parcel parcelL = l(2, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // P5.InterfaceC1007b
    public final void q3(A5.b bVar, int i10, O5.l lVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, bVar);
        parcelM3.writeInt(i10);
        I5.u.d(parcelM3, lVar);
        T3(7, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final InterfaceC0632d r1() {
        InterfaceC0632d c0630b;
        Parcel parcelL = l(109, M3());
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = AbstractBinderC0631c.f2919e;
        if (strongBinder == null) {
            c0630b = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMapCapabilitiesDelegate");
            c0630b = iInterfaceQueryLocalInterface instanceof InterfaceC0632d ? (InterfaceC0632d) iInterfaceQueryLocalInterface : new C0630b(strongBinder);
        }
        parcelL.recycle();
        return c0630b;
    }

    @Override // P5.InterfaceC1007b
    public final I5.D s0(C1026n c1026n) {
        I5.D b10;
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, c1026n);
        Parcel parcelL = l(12, parcelM3);
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = I5.C.f2916e;
        if (strongBinder == null) {
            b10 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
            b10 = iInterfaceQueryLocalInterface instanceof I5.D ? (I5.D) iInterfaceQueryLocalInterface : new I5.B(strongBinder);
        }
        parcelL.recycle();
        return b10;
    }

    @Override // P5.InterfaceC1007b
    public final InterfaceC1010e s2() {
        InterfaceC1010e sVar;
        Parcel parcelL = l(25, M3());
        IBinder strongBinder = parcelL.readStrongBinder();
        if (strongBinder == null) {
            sVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            sVar = iInterfaceQueryLocalInterface instanceof InterfaceC1010e ? (InterfaceC1010e) iInterfaceQueryLocalInterface : new s(strongBinder);
        }
        parcelL.recycle();
        return sVar;
    }

    @Override // P5.InterfaceC1007b
    public final void setBuildingsEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(41, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final boolean setIndoorEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        Parcel parcelL = l(20, parcelM3);
        boolean z11 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z11;
    }

    @Override // P5.InterfaceC1007b
    public final void setMapType(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(16, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void setMyLocationEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(22, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void setTrafficEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(18, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final InterfaceC1009d u() {
        InterfaceC1009d pVar;
        Parcel parcelL = l(26, M3());
        IBinder strongBinder = parcelL.readStrongBinder();
        if (strongBinder == null) {
            pVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
            pVar = iInterfaceQueryLocalInterface instanceof InterfaceC1009d ? (InterfaceC1009d) iInterfaceQueryLocalInterface : new p(strongBinder);
        }
        parcelL.recycle();
        return pVar;
    }

    @Override // P5.InterfaceC1007b
    public final void u3(O5.z zVar, A5.c cVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, zVar);
        I5.u.d(parcelM3, cVar);
        T3(38, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void w2(O5.C c10) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, c10);
        T3(99, parcelM3);
    }

    @Override // P5.InterfaceC1007b
    public final void x0(int i10, int i11, int i12, int i13) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        parcelM3.writeInt(i11);
        parcelM3.writeInt(i12);
        parcelM3.writeInt(i13);
        T3(39, parcelM3);
    }
}
