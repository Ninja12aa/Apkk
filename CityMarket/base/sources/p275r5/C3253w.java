package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: renamed from: r5.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3253w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 != 2) {
                b.w(parcel, i10);
            } else {
                strG = b.g(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new C3235d(iS, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3235d[i10];
    }
}
