package I5;

import Q5.E;
import Q5.P;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r extends t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f2923e = 0;

    public r() {
        super("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        int i11 = parcel.readInt();
        int i12 = parcel.readInt();
        int i13 = parcel.readInt();
        u.b(parcel);
        E tile = ((P) this).f6226f.getTile(i11, i12, i13);
        parcel2.writeNoException();
        if (tile == null) {
            parcel2.writeInt(0);
        } else {
            parcel2.writeInt(1);
            tile.writeToParcel(parcel2, 1);
        }
        return true;
    }
}
