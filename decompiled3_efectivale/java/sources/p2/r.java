package p2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.Tile;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 0;
        byte[] bArr = null;
        int i7 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 2) {
                if (u6 != 3) {
                    if (u6 != 4) {
                        u1.a.L(parcel, C);
                    } else {
                        bArr = u1.a.g(parcel, C);
                    }
                } else {
                    i7 = u1.a.E(parcel, C);
                }
            } else {
                i6 = u1.a.E(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new Tile(i6, i7, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new Tile[i6];
    }
}
