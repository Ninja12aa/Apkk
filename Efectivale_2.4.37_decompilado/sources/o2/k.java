package o2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzaa;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.IUiSettingsDelegate;
import com.google.android.gms.maps.internal.zzam;
import com.google.android.gms.maps.internal.zzau;
import com.google.android.gms.maps.internal.zzd;
import com.google.android.gms.maps.internal.zzn;
import com.google.android.gms.maps.model.MarkerOptions;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k extends j2.a implements IGoogleMapDelegate {
    /* JADX INFO: Access modifiers changed from: package-private */
    public k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final zzaa B0(MarkerOptions markerOptions) {
        Parcel D0 = D0();
        j2.e.d(D0, markerOptions);
        Parcel O = O(11, D0);
        zzaa D02 = j2.i.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void D(IObjectWrapper iObjectWrapper) {
        Parcel D0 = D0();
        j2.e.e(D0, iObjectWrapper);
        E0(4, D0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void G(IObjectWrapper iObjectWrapper, int i6, zzd zzdVar) {
        Parcel D0 = D0();
        j2.e.e(D0, iObjectWrapper);
        D0.writeInt(i6);
        j2.e.e(D0, zzdVar);
        E0(7, D0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void H(zzau zzauVar) {
        Parcel D0 = D0();
        j2.e.e(D0, zzauVar);
        E0(30, D0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void S(zzam zzamVar) {
        Parcel D0 = D0();
        j2.e.e(D0, zzamVar);
        E0(28, D0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final IUiSettingsDelegate Y() {
        IUiSettingsDelegate fVar;
        Parcel O = O(25, D0());
        IBinder readStrongBinder = O.readStrongBinder();
        if (readStrongBinder == null) {
            fVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            if (queryLocalInterface instanceof IUiSettingsDelegate) {
                fVar = (IUiSettingsDelegate) queryLocalInterface;
            } else {
                fVar = new f(readStrongBinder);
            }
        }
        O.recycle();
        return fVar;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void clear() {
        E0(14, D0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void q0(zzn zznVar) {
        Parcel D0 = D0();
        j2.e.e(D0, zznVar);
        E0(27, D0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void r0(boolean z6) {
        Parcel D0 = D0();
        j2.e.c(D0, z6);
        E0(22, D0);
    }
}
