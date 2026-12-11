package w;

import B.E;
import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public final DynamicRangeProfiles f12261a;

    public d(Object obj) {
        this.f12261a = (DynamicRangeProfiles) obj;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l6 = (Long) it.next();
            long longValue = l6.longValue();
            E e6 = (E) AbstractC1811a.f12259a.get(l6);
            v0.e.f(e6, "Dynamic range profile cannot be converted to a DynamicRange object: " + longValue);
            hashSet.add(e6);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // w.c
    public final Set a() {
        return d(this.f12261a.getSupportedProfiles());
    }

    @Override // w.c
    public final DynamicRangeProfiles b() {
        return this.f12261a;
    }

    @Override // w.c
    public final Set c(E e6) {
        Long a3 = AbstractC1811a.a(e6, this.f12261a);
        v0.e.b(a3 != null, "DynamicRange is not supported: " + e6);
        return d(this.f12261a.getProfileCaptureRequestConstraints(a3.longValue()));
    }
}
