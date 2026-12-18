package j2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzi;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f extends a implements zzi {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper j0(int i6) {
        Parcel D0 = D0();
        D0.writeInt(i6);
        Parcel O = O(1, D0);
        IObjectWrapper D02 = IObjectWrapper.a.D0(O.readStrongBinder());
        O.recycle();
        return D02;
    }
}
