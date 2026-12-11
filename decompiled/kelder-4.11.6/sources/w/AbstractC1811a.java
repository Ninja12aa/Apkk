package w;

import B.E;
import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1811a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f12259a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f12260b;

    static {
        E e6;
        HashMap hashMap = new HashMap();
        f12259a = hashMap;
        HashMap hashMap2 = new HashMap();
        f12260b = hashMap2;
        E e7 = E.f71d;
        hashMap.put(1L, e7);
        hashMap2.put(e7, Collections.singletonList(1L));
        hashMap.put(2L, E.f72e);
        hashMap2.put((E) hashMap.get(2L), Collections.singletonList(2L));
        E e8 = E.f73f;
        hashMap.put(4L, e8);
        hashMap2.put(e8, Collections.singletonList(4L));
        E e9 = E.f74g;
        hashMap.put(8L, e9);
        hashMap2.put(e9, Collections.singletonList(8L));
        List asList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = asList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            e6 = E.f75h;
            if (!hasNext) {
                break;
            }
            f12259a.put((Long) it.next(), e6);
        }
        f12260b.put(e6, asList);
        List asList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = asList2.iterator();
        while (true) {
            boolean hasNext2 = it2.hasNext();
            E e10 = E.f76i;
            if (!hasNext2) {
                f12260b.put(e10, asList2);
                return;
            } else {
                f12259a.put((Long) it2.next(), e10);
            }
        }
    }

    public static Long a(E e6, DynamicRangeProfiles dynamicRangeProfiles) {
        Set supportedProfiles;
        List<Long> list = (List) f12260b.get(e6);
        if (list == null) {
            return null;
        }
        supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l6 : list) {
            if (supportedProfiles.contains(l6)) {
                return l6;
            }
        }
        return null;
    }
}
