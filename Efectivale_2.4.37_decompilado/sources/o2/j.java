package o2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzi;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.internal.zzf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j extends j2.a implements zzf {
    /* JADX INFO: Access modifiers changed from: package-private */
    public j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final IMapViewDelegate a0(IObjectWrapper iObjectWrapper, GoogleMapOptions googleMapOptions) {
        IMapViewDelegate lVar;
        Parcel D0 = D0();
        j2.e.e(D0, iObjectWrapper);
        j2.e.d(D0, googleMapOptions);
        Parcel O = O(3, D0);
        IBinder readStrongBinder = O.readStrongBinder();
        if (readStrongBinder == null) {
            lVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof IMapViewDelegate) {
                lVar = (IMapViewDelegate) queryLocalInterface;
            } else {
                lVar = new l(readStrongBinder);
            }
        }
        O.recycle();
        return lVar;
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final void h(IObjectWrapper iObjectWrapper, int i6) {
        Parcel D0 = D0();
        j2.e.e(D0, iObjectWrapper);
        D0.writeInt(i6);
        E0(6, D0);
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final void x(IObjectWrapper iObjectWrapper, int i6) {
        Parcel D0 = D0();
        j2.e.e(D0, iObjectWrapper);
        D0.writeInt(i6);
        E0(10, D0);
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final int zzd() {
        Parcel O = O(9, D0());
        int readInt = O.readInt();
        O.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final ICameraUpdateFactoryDelegate zze() {
        ICameraUpdateFactoryDelegate eVar;
        Parcel O = O(4, D0());
        IBinder readStrongBinder = O.readStrongBinder();
        if (readStrongBinder == null) {
            eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof ICameraUpdateFactoryDelegate) {
                eVar = (ICameraUpdateFactoryDelegate) queryLocalInterface;
            } else {
                eVar = new e(readStrongBinder);
            }
        }
        O.recycle();
        return eVar;
    }

    @Override // com.google.android.gms.maps.internal.zzf
    public final zzi zzj() {
        Parcel O = O(5, D0());
        zzi D0 = j2.g.D0(O.readStrongBinder());
        O.recycle();
        return D0;
    }
}
