package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1110j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        u6 u6Var = null;
        String strG3 = null;
        C c10 = null;
        C c11 = null;
        C c12 = null;
        long jT = 0;
        long jT2 = 0;
        long jT3 = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    u6Var = (u6) p291s5.b.f(parcel, i10, u6.CREATOR);
                    break;
                case 5:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 6:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 7:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case '\b':
                    c10 = (C) p291s5.b.f(parcel, i10, C.CREATOR);
                    break;
                case '\t':
                    jT2 = p291s5.b.t(parcel, i10);
                    break;
                case '\n':
                    c11 = (C) p291s5.b.f(parcel, i10, C.CREATOR);
                    break;
                case 11:
                    jT3 = p291s5.b.t(parcel, i10);
                    break;
                case '\f':
                    c12 = (C) p291s5.b.f(parcel, i10, C.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1102i(strG, strG2, u6Var, jT, zM, strG3, c10, jT2, c11, jT3, c12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1102i[i10];
    }
}
