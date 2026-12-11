package D;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Q0 {

    /* renamed from: i, reason: collision with root package name */
    public static final List f969i = Arrays.asList(1, 5, 3);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f970a;

    /* renamed from: b, reason: collision with root package name */
    public final C0087j f971b;

    /* renamed from: c, reason: collision with root package name */
    public final List f972c;

    /* renamed from: d, reason: collision with root package name */
    public final List f973d;

    /* renamed from: e, reason: collision with root package name */
    public final List f974e;

    /* renamed from: f, reason: collision with root package name */
    public final O0 f975f;

    /* renamed from: g, reason: collision with root package name */
    public final O f976g;

    /* renamed from: h, reason: collision with root package name */
    public final InputConfiguration f977h;

    public Q0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, O o6, O0 o02, InputConfiguration inputConfiguration, C0087j c0087j) {
        this.f970a = arrayList;
        this.f972c = Collections.unmodifiableList(arrayList2);
        this.f973d = Collections.unmodifiableList(arrayList3);
        this.f974e = Collections.unmodifiableList(arrayList4);
        this.f975f = o02;
        this.f976g = o6;
        this.f977h = inputConfiguration;
        this.f971b = c0087j;
    }

    public static Q0 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        C0100p0 s6 = C0100p0.s();
        ArrayList arrayList5 = new ArrayList();
        C0103r0 a3 = C0103r0.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        C0111v0 q2 = C0111v0.q(s6);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        V0 v02 = V0.f1005b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a3.f1006a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new Q0(arrayList, arrayList2, arrayList3, arrayList4, new O(arrayList6, q2, -1, false, arrayList7, false, new V0(arrayMap), null), null, null, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f970a.iterator();
        while (it.hasNext()) {
            C0087j c0087j = (C0087j) it.next();
            arrayList.add(c0087j.f1123a);
            Iterator it2 = c0087j.f1124b.iterator();
            while (it2.hasNext()) {
                arrayList.add((X) it2.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
