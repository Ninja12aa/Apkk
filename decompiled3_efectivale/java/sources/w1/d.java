package w1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        Long l6 = null;
        Long l7 = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            if (u6 != 5) {
                                u1.a.L(parcel, C);
                            } else {
                                i8 = u1.a.E(parcel, C);
                            }
                        } else {
                            l7 = u1.a.I(parcel, C);
                        }
                    } else {
                        l6 = u1.a.I(parcel, C);
                    }
                } else {
                    i7 = u1.a.E(parcel, C);
                }
            } else {
                i6 = u1.a.E(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new ModuleInstallStatusUpdate(i6, i7, l6, l7, i8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new ModuleInstallStatusUpdate[i6];
    }
}
