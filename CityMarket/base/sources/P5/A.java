package P5;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A extends I5.t implements IInterface {
    public A() {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        ((O5.C) this).f5480e.onCameraIdle();
        parcel2.writeNoException();
        return true;
    }
}
