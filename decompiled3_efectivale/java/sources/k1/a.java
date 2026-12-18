package k1;

import android.util.SparseArray;
import c1.d;
import java.util.HashMap;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static SparseArray f13196a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f13197b;

    static {
        HashMap hashMap = new HashMap();
        f13197b = hashMap;
        hashMap.put(d.DEFAULT, 0);
        f13197b.put(d.VERY_LOW, 1);
        f13197b.put(d.HIGHEST, 2);
        for (d dVar : f13197b.keySet()) {
            f13196a.append(((Integer) f13197b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f13197b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i6) {
        d dVar = (d) f13196a.get(i6);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i6);
    }
}
