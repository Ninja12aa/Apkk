package p2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        StrokeStyle strokeStyle = null;
        double d6 = 0.0d;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 2) {
                if (u6 != 3) {
                    u1.a.L(parcel, C);
                } else {
                    d6 = u1.a.y(parcel, C);
                }
            } else {
                strokeStyle = (StrokeStyle) u1.a.n(parcel, C, StrokeStyle.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new StyleSpan(strokeStyle, d6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new StyleSpan[i6];
    }
}
