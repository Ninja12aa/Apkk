package p243p5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    public static final c a(Parcel parcel) {
        int iX = b.x(parcel);
        boolean zM = false;
        f fVar = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                fVar = (f) b.f(parcel, i10, f.CREATOR);
            } else if (c10 != 2) {
                b.w(parcel, i10);
            } else {
                zM = b.m(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new c(fVar, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
