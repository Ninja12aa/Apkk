package U5;

import android.os.Parcel;
import android.os.Parcelable;
import p227o5.C3125b;
import p275r5.N;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        C3125b c3125b = null;
        int iS = 0;
        N n10 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 2) {
                c3125b = (C3125b) p291s5.b.f(parcel, i10, C3125b.CREATOR);
            } else if (c10 != 3) {
                p291s5.b.w(parcel, i10);
            } else {
                n10 = (N) p291s5.b.f(parcel, i10, N.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new l(iS, c3125b, n10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l[i10];
    }
}
