package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class a0 extends AbstractC1390a {
    public static final Parcelable.Creator<a0> CREATOR = new Y(7);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3710a;

    public a0(ArrayList arrayList) {
        com.google.android.gms.common.internal.D.g(arrayList);
        this.f3710a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        ArrayList arrayList = a0Var.f3710a;
        ArrayList arrayList2 = this.f3710a;
        return arrayList2.containsAll(arrayList) && a0Var.f3710a.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f3710a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.O(parcel, 1, this.f3710a, false);
        p8.a.S(R8, parcel);
    }
}
