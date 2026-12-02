package A2;

import O2.AbstractC0323q8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t6 = AbstractC0323q8.t(parcel);
        ArrayList arrayList = null;
        String str = null;
        boolean z3 = false;
        String str2 = null;
        while (parcel.dataPosition() < t6) {
            int readInt = parcel.readInt();
            char c6 = (char) readInt;
            if (c6 != 1) {
                if (c6 != 2) {
                    if (c6 != 3) {
                        if (c6 != 4) {
                            AbstractC0323q8.s(parcel, readInt);
                        } else {
                            str = AbstractC0323q8.e(parcel, readInt);
                        }
                    } else {
                        str2 = AbstractC0323q8.e(parcel, readInt);
                    }
                } else {
                    z3 = AbstractC0323q8.j(parcel, readInt);
                }
            } else {
                arrayList = AbstractC0323q8.h(parcel, readInt, s2.d.CREATOR);
            }
        }
        AbstractC0323q8.i(parcel, t6);
        return new a(arrayList, z3, str2, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new a[i6];
    }
}
