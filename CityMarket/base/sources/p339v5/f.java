package p339v5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p227o5.C3127d;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        ArrayList arrayListK = null;
        String strG = null;
        boolean zM = false;
        String strG2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListK = b.k(parcel, i10, C3127d.CREATOR);
            } else if (c10 == 2) {
                zM = b.m(parcel, i10);
            } else if (c10 == 3) {
                strG2 = b.g(parcel, i10);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                strG = b.g(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new a(arrayListK, zM, strG2, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
