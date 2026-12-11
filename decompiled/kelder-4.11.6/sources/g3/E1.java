package g3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class E1 extends G2.a {
    public static final Parcelable.Creator<E1> CREATOR = new C1409v(3);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f9052S;

    public E1(ArrayList arrayList) {
        this.f9052S = arrayList;
    }

    public static E1 a(EnumC1349a1... enumC1349a1Arr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(enumC1349a1Arr[0].f9434S));
        return new E1(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        ArrayList arrayList = this.f9052S;
        if (arrayList != null) {
            int l7 = AbstractC0359z.l(parcel, 1);
            int size = arrayList.size();
            parcel.writeInt(size);
            for (int i6 = 0; i6 < size; i6++) {
                parcel.writeInt(((Integer) arrayList.get(i6)).intValue());
            }
            AbstractC0359z.m(parcel, l7);
        }
        AbstractC0359z.m(parcel, l6);
    }
}
