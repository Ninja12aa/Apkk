package N5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.identity.b0;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ArrayList arrayListK = null;
        int iS = 0;
        String strG = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListK = p291s5.b.k(parcel, i10, b0.CREATOR);
            } else if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                strG = p291s5.b.g(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C0924e(arrayListK, iS, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0924e[i10];
    }
}
