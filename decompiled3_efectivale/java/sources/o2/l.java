package o2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.internal.zzas;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class l extends j2.a implements IMapViewDelegate {
    /* JADX INFO: Access modifiers changed from: package-private */
    public l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void a() {
        E0(3, D0());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void b(Bundle bundle) {
        Parcel D0 = D0();
        j2.e.d(D0, bundle);
        E0(2, D0);
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void d0(zzas zzasVar) {
        Parcel D0 = D0();
        j2.e.e(D0, zzasVar);
        E0(9, D0);
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final IObjectWrapper l0() {
        Parcel O = O(8, D0());
        IObjectWrapper D0 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D0;
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void onDestroy() {
        E0(5, D0());
    }

    @Override // com.google.android.gms.maps.internal.IMapViewDelegate
    public final void onLowMemory() {
        E0(6, D0());
    }
}
