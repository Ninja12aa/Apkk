package k1;

import android.util.SparseArray;
import c1.d;
import java.util.HashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static SparseArray f13199a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f13200b;

    static {
        HashMap hashMap = new HashMap();
        f13200b = hashMap;
        hashMap.put(d.DEFAULT, 0);
        f13200b.put(d.VERY_LOW, 1);
        f13200b.put(d.HIGHEST, 2);
        for (d dVar : f13200b.keySet()) {
            f13199a.append(((Integer) f13200b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f13200b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i6) {
        d dVar = (d) f13199a.get(i6);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i6);
    }
}
