package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class N extends AbstractC1390a {
    public static final Parcelable.Creator<N> CREATOR = new H3.b(21);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3691a;

    public N(ArrayList arrayList) {
        this.f3691a = arrayList;
    }

    public final boolean equals(Object obj) {
        ArrayList arrayList;
        if (!(obj instanceof N)) {
            return false;
        }
        N n2 = (N) obj;
        ArrayList arrayList2 = this.f3691a;
        if (arrayList2 == null && n2.f3691a == null) {
            return true;
        }
        return arrayList2 != null && (arrayList = n2.f3691a) != null && arrayList2.containsAll(arrayList) && n2.f3691a.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f3691a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.O(parcel, 1, this.f3691a, false);
        p8.a.S(R8, parcel);
    }
}
