package p2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.MapStyleOptions;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            if (u1.a.u(C) != 2) {
                u1.a.L(parcel, C);
            } else {
                str = u1.a.o(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new MapStyleOptions(str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new MapStyleOptions[i6];
    }
}
