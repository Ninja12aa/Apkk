package z3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o3.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class h extends AbstractC1390a {
    public static final Parcelable.Creator<h> CREATOR = new s(27);

    /* renamed from: a, reason: collision with root package name */
    public final int f18042a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f18043b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18044c;

    public h(int i9, String str, ArrayList arrayList) {
        this.f18042a = i9;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = (f) arrayList.get(i10);
            String str2 = fVar.f18037b;
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList2 = fVar.f18038c;
            D.g(arrayList2);
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                g gVar = (g) arrayList2.get(i11);
                hashMap2.put(gVar.f18040b, gVar.f18041c);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f18043b = hashMap;
        D.g(str);
        this.f18044c = str;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) hashMap.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((C1554a) map.get((String) it2.next())).f18027w = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HashMap hashMap = this.f18043b;
        for (String str : hashMap.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) hashMap.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f18042a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f18043b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new f(str, (Map) hashMap.get(str)));
        }
        p8.a.O(parcel, 2, arrayList, false);
        p8.a.L(parcel, 3, this.f18044c, false);
        p8.a.S(R8, parcel);
    }
}
