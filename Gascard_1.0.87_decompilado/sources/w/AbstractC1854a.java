package w;

import B.E;
import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1854a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f13851a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f13852b;

    static {
        E e5;
        HashMap hashMap = new HashMap();
        f13851a = hashMap;
        HashMap hashMap2 = new HashMap();
        f13852b = hashMap2;
        E e6 = E.f107d;
        hashMap.put(1L, e6);
        hashMap2.put(e6, Collections.singletonList(1L));
        hashMap.put(2L, E.f108e);
        hashMap2.put((E) hashMap.get(2L), Collections.singletonList(2L));
        E e7 = E.f109f;
        hashMap.put(4L, e7);
        hashMap2.put(e7, Collections.singletonList(4L));
        E e8 = E.f110g;
        hashMap.put(8L, e8);
        hashMap2.put(e8, Collections.singletonList(8L));
        List asList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = asList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            e5 = E.f111h;
            if (!hasNext) {
                break;
            }
            f13851a.put((Long) it.next(), e5);
        }
        f13852b.put(e5, asList);
        List asList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = asList2.iterator();
        while (true) {
            boolean hasNext2 = it2.hasNext();
            E e9 = E.f112i;
            if (hasNext2) {
                f13851a.put((Long) it2.next(), e9);
            } else {
                f13852b.put(e9, asList2);
                return;
            }
        }
    }

    public static Long a(E e5, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) f13852b.get(e5);
        if (list != null) {
            Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
            for (Long l4 : list) {
                if (supportedProfiles.contains(l4)) {
                    return l4;
                }
            }
            return null;
        }
        return null;
    }
}
