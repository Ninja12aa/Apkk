package p275r5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p227o5.C3127d;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        Bundle bundleA = null;
        C3237f c3237f = null;
        int iS = 0;
        C3127d[] c3127dArr = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                bundleA = b.a(parcel, i10);
            } else if (c10 == 2) {
                c3127dArr = (C3127d[]) b.j(parcel, i10, C3127d.CREATOR);
            } else if (c10 == 3) {
                iS = b.s(parcel, i10);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                c3237f = (C3237f) b.f(parcel, i10, C3237f.CREATOR);
            }
        }
        b.l(parcel, iX);
        return new f0(bundleA, c3127dArr, iS, c3237f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f0[i10];
    }
}
