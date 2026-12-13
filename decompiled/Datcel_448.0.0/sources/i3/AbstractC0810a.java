package i3;

import V2.d;
import android.util.SparseArray;
import h.e;
import java.util.HashMap;

/* renamed from: i3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0810a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f12461a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f12462b;

    static {
        HashMap hashMap = new HashMap();
        f12462b = hashMap;
        hashMap.put(d.f7029a, 0);
        hashMap.put(d.f7030b, 1);
        hashMap.put(d.f7031c, 2);
        for (d dVar : hashMap.keySet()) {
            f12461a.append(((Integer) f12462b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f12462b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i9) {
        d dVar = (d) f12461a.get(i9);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(e.i(i9, "Unknown Priority for value "));
    }
}
