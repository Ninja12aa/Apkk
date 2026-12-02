package H;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G0 {
    public static final List j = Arrays.asList(1, 5, 3);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1161a;

    /* renamed from: b, reason: collision with root package name */
    public final C0081j f1162b;

    /* renamed from: c, reason: collision with root package name */
    public final List f1163c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1164d;

    /* renamed from: e, reason: collision with root package name */
    public final List f1165e;

    /* renamed from: f, reason: collision with root package name */
    public final D0 f1166f;

    /* renamed from: g, reason: collision with root package name */
    public final S f1167g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1168h;

    /* renamed from: i, reason: collision with root package name */
    public final InputConfiguration f1169i;

    public G0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, S s6, D0 d02, InputConfiguration inputConfiguration, int i6, C0081j c0081j) {
        this.f1161a = arrayList;
        this.f1163c = Collections.unmodifiableList(arrayList2);
        this.f1164d = Collections.unmodifiableList(arrayList3);
        this.f1165e = Collections.unmodifiableList(arrayList4);
        this.f1166f = d02;
        this.f1167g = s6;
        this.f1169i = inputConfiguration;
        this.f1168h = i6;
        this.f1162b = c0081j;
    }

    public static G0 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        C0090n0 k6 = C0090n0.k();
        ArrayList arrayList5 = new ArrayList();
        C0094p0 a6 = C0094p0.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        C0099s0 c6 = C0099s0.c(k6);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        R0 r02 = R0.f1215b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a6.f1216a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new G0(arrayList, arrayList2, arrayList3, arrayList4, new S(arrayList6, c6, -1, arrayList7, false, new R0(arrayMap), null), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f1161a.iterator();
        while (it.hasNext()) {
            C0081j c0081j = (C0081j) it.next();
            arrayList.add(c0081j.f1331a);
            Iterator it2 = c0081j.f1332b.iterator();
            while (it2.hasNext()) {
                arrayList.add((Y) it2.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
