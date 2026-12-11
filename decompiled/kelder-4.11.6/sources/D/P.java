package D;

import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final O f960a;

    public P() {
        HashSet hashSet = new HashSet();
        C0100p0 s6 = C0100p0.s();
        ArrayList arrayList = new ArrayList();
        C0103r0 a3 = C0103r0.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C0111v0 q2 = C0111v0.q(s6);
        ArrayList arrayList3 = new ArrayList(arrayList);
        V0 v02 = V0.f1005b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a3.f1006a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        this.f960a = new O(arrayList2, q2, -1, false, arrayList3, false, new V0(arrayMap), null);
    }
}
