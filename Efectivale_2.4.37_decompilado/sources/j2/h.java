package j2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzaa;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h extends a implements zzaa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void J(IObjectWrapper iObjectWrapper) {
        Parcel D0 = D0();
        e.e(D0, iObjectWrapper);
        E0(29, D0);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final boolean M(zzaa zzaaVar) {
        Parcel D0 = D0();
        e.e(D0, zzaaVar);
        Parcel O = O(16, D0);
        boolean f6 = e.f(O);
        O.recycle();
        return f6;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final void T(IObjectWrapper iObjectWrapper) {
        Parcel D0 = D0();
        e.e(D0, iObjectWrapper);
        E0(18, D0);
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final int zzg() {
        Parcel O = O(17, D0());
        int readInt = O.readInt();
        O.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.maps.zzaa
    public final IObjectWrapper zzh() {
        Parcel O = O(30, D0());
        IObjectWrapper D0 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D0;
    }
}
