package S5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ArrayList<Integer> arrayListE = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p291s5.b.w(parcel, i10);
            } else {
                arrayListE = p291s5.b.e(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new V5(arrayListE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new V5[i10];
    }
}
