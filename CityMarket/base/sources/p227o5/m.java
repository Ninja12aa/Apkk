package p227o5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        PendingIntent pendingIntent = null;
        String strG = null;
        Integer numValueOf = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                iS2 = b.s(parcel, i10);
            } else if (c10 == 3) {
                pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 == 4) {
                strG = b.g(parcel, i10);
            } else if (c10 != 5) {
                b.w(parcel, i10);
            } else {
                int iV = b.v(parcel, i10);
                if (iV == 0) {
                    numValueOf = null;
                } else {
                    b.z(parcel, iV, 4);
                    numValueOf = Integer.valueOf(parcel.readInt());
                }
            }
        }
        b.l(parcel, iX);
        return new C3125b(iS, iS2, pendingIntent, strG, numValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3125b[i10];
    }
}
