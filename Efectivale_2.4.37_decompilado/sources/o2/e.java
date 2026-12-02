package o2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e extends j2.a implements ICameraUpdateFactoryDelegate {
    /* JADX INFO: Access modifiers changed from: package-private */
    public e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper A(LatLng latLng) {
        Parcel D0 = D0();
        j2.e.d(D0, latLng);
        Parcel O = O(8, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper p0(float f6) {
        Parcel D0 = D0();
        D0.writeFloat(f6);
        Parcel O = O(4, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }
}
