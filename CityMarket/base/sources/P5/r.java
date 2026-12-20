package P5;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r extends I5.t implements IInterface {
    public r() {
        super("com.google.android.gms.maps.internal.ICancelableCallback");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1 || i10 == 2) {
            throw null;
        }
        return false;
    }
}
