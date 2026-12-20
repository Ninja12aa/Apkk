package P5;

import I5.C0629a;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends C0629a implements w {
    public v(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // P5.w
    public final void G2(A5.c cVar, String str) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, cVar);
        parcelM3.writeString(str);
        T3(12, parcelM3);
    }

    @Override // P5.w
    public final InterfaceC1008c V2(A5.c cVar, GoogleMapOptions googleMapOptions) {
        InterfaceC1008c zVar;
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, cVar);
        I5.u.c(parcelM3, googleMapOptions);
        Parcel parcelL = l(3, parcelM3);
        IBinder strongBinder = parcelL.readStrongBinder();
        if (strongBinder == null) {
            zVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            zVar = iInterfaceQueryLocalInterface instanceof InterfaceC1008c ? (InterfaceC1008c) iInterfaceQueryLocalInterface : new z(strongBinder);
        }
        parcelL.recycle();
        return zVar;
    }

    @Override // P5.w
    public final void X1(A5.c cVar, int i10) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, cVar);
        parcelM3.writeInt(i10);
        T3(10, parcelM3);
    }

    @Override // P5.w
    public final void h1(A5.c cVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, cVar);
        T3(11, parcelM3);
    }

    @Override // P5.w
    public final void h2(A5.c cVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, cVar);
        parcelM3.writeInt(20000000);
        T3(6, parcelM3);
    }

    @Override // P5.w
    public final I5.x i() {
        I5.x vVar;
        Parcel parcelL = l(5, M3());
        IBinder strongBinder = parcelL.readStrongBinder();
        int i10 = I5.w.f2925e;
        if (strongBinder == null) {
            vVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            vVar = iInterfaceQueryLocalInterface instanceof I5.x ? (I5.x) iInterfaceQueryLocalInterface : new I5.v(strongBinder);
        }
        parcelL.recycle();
        return vVar;
    }

    @Override // P5.w
    public final int zzd() {
        Parcel parcelL = l(9, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }

    @Override // P5.w
    public final InterfaceC1006a zze() {
        InterfaceC1006a mVar;
        Parcel parcelL = l(4, M3());
        IBinder strongBinder = parcelL.readStrongBinder();
        if (strongBinder == null) {
            mVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            mVar = iInterfaceQueryLocalInterface instanceof InterfaceC1006a ? (InterfaceC1006a) iInterfaceQueryLocalInterface : new m(strongBinder);
        }
        parcelL.recycle();
        return mVar;
    }
}
