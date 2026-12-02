package t1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = -1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        String str = null;
        String str2 = null;
        long j6 = 0;
        long j7 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 2:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 3:
                    i9 = u1.a.E(parcel, C);
                    break;
                case 4:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 5:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 6:
                    str = u1.a.o(parcel, C);
                    break;
                case 7:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 8:
                    i10 = u1.a.E(parcel, C);
                    break;
                case 9:
                    i6 = u1.a.E(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new MethodInvocation(i7, i8, i9, j6, j7, str, str2, i10, i6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new MethodInvocation[i6];
    }
}
