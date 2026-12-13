package y3;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import o3.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class a extends AbstractC1390a {
    public static final Parcelable.Creator<a> CREATOR = new s(24);

    /* renamed from: a, reason: collision with root package name */
    public final int f17831a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f17832b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f17833c = new SparseArray();

    public a(int i9, ArrayList arrayList) {
        this.f17831a = i9;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) arrayList.get(i10);
            String str = cVar.f17837b;
            int i11 = cVar.f17838c;
            this.f17832b.put(str, Integer.valueOf(i11));
            this.f17833c.put(i11, str);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f17831a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f17832b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new c(str, ((Integer) hashMap.get(str)).intValue()));
        }
        p8.a.O(parcel, 2, arrayList, false);
        p8.a.S(R8, parcel);
    }
}
