package z3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Map;
import o3.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class f extends AbstractC1390a {
    public static final Parcelable.Creator<f> CREATOR = new s(28);

    /* renamed from: a, reason: collision with root package name */
    public final int f18036a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18037b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f18038c;

    public f(int i9, String str, ArrayList arrayList) {
        this.f18036a = i9;
        this.f18037b = str;
        this.f18038c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f18036a);
        p8.a.L(parcel, 2, this.f18037b, false);
        p8.a.O(parcel, 3, this.f18038c, false);
        p8.a.S(R8, parcel);
    }

    public f(String str, Map map) {
        ArrayList arrayList;
        this.f18036a = 1;
        this.f18037b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new g((C1554a) map.get(str2), str2));
            }
        }
        this.f18038c = arrayList;
    }
}
