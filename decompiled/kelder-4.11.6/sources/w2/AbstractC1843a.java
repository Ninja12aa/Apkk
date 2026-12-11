package w2;

import android.util.SparseArray;
import j2.EnumC1468d;
import java.util.HashMap;

/* renamed from: w2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1843a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f12380a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f12381b;

    static {
        HashMap hashMap = new HashMap();
        f12381b = hashMap;
        hashMap.put(EnumC1468d.f10266S, 0);
        hashMap.put(EnumC1468d.f10267T, 1);
        hashMap.put(EnumC1468d.f10268U, 2);
        for (EnumC1468d enumC1468d : hashMap.keySet()) {
            f12380a.append(((Integer) f12381b.get(enumC1468d)).intValue(), enumC1468d);
        }
    }

    public static int a(EnumC1468d enumC1468d) {
        Integer num = (Integer) f12381b.get(enumC1468d);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC1468d);
    }

    public static EnumC1468d b(int i5) {
        EnumC1468d enumC1468d = (EnumC1468d) f12380a.get(i5);
        if (enumC1468d != null) {
            return enumC1468d;
        }
        throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Unknown Priority for value "));
    }
}
