package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class y extends AbstractC1390a {
    public static final Parcelable.Creator<y> CREATOR = new C0325c(5);

    /* renamed from: a, reason: collision with root package name */
    public final List f8021a;

    /* renamed from: b, reason: collision with root package name */
    public final List f8022b;

    public y(ArrayList arrayList, ArrayList arrayList2) {
        this.f8021a = arrayList == null ? new ArrayList() : arrayList;
        this.f8022b = arrayList2 == null ? new ArrayList() : arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.O(parcel, 1, this.f8021a, false);
        p8.a.O(parcel, 2, this.f8022b, false);
        p8.a.S(R8, parcel);
    }
}
