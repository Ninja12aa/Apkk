package p227o5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        boolean zM = false;
        String strG = null;
        IBinder iBinderR = null;
        boolean zM2 = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = b.g(parcel, i10);
            } else if (c10 == 2) {
                iBinderR = b.r(parcel, i10);
            } else if (c10 == 3) {
                zM = b.m(parcel, i10);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                zM2 = b.m(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new E(strG, iBinderR, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E[i10];
    }
}
