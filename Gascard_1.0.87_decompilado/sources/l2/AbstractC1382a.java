package l2;

import B.AbstractC0025m0;
import Y1.d;
import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1382a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f11496a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f11497b;

    static {
        HashMap hashMap = new HashMap();
        f11497b = hashMap;
        hashMap.put(d.DEFAULT, 0);
        hashMap.put(d.VERY_LOW, 1);
        hashMap.put(d.HIGHEST, 2);
        for (d dVar : hashMap.keySet()) {
            f11496a.append(((Integer) f11497b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f11497b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i6) {
        d dVar = (d) f11496a.get(i6);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Unknown Priority for value "));
    }
}
