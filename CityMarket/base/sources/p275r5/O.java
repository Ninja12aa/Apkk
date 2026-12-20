package p275r5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p227o5.C3125b;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class O implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        int iS = 0;
        boolean zM = false;
        boolean zM2 = false;
        IBinder iBinderR = null;
        C3125b c3125b = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                iBinderR = b.r(parcel, i10);
            } else if (c10 == 3) {
                c3125b = (C3125b) b.f(parcel, i10, C3125b.CREATOR);
            } else if (c10 == 4) {
                zM = b.m(parcel, i10);
            } else if (c10 != 5) {
                b.w(parcel, i10);
            } else {
                zM2 = b.m(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new N(iS, iBinderR, c3125b, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new N[i10];
    }
}
