package m2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.SleepClassifyEvent;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        int i13 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 3:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 4:
                    i9 = u1.a.E(parcel, C);
                    break;
                case 5:
                    i10 = u1.a.E(parcel, C);
                    break;
                case 6:
                    i11 = u1.a.E(parcel, C);
                    break;
                case 7:
                    i12 = u1.a.E(parcel, C);
                    break;
                case 8:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 9:
                    i13 = u1.a.E(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new SleepClassifyEvent(i6, i7, i8, i9, i10, i11, i12, z6, i13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new SleepClassifyEvent[i6];
    }
}
