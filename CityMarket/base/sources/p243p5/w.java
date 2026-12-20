package p243p5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p227o5.C3125b;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        C3125b c3125b = null;
        int iS = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                c3125b = (C3125b) b.f(parcel, i10, C3125b.CREATOR);
            }
        }
        b.l(parcel, iX);
        return new Status(iS, strG, pendingIntent, c3125b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
