package w;

import B.E;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import m0.AbstractC1394c;
import o0.C1492b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13853a;

    public c(Object obj) {
        this.f13853a = (DynamicRangeProfiles) obj;
    }

    public static c d(v.i iVar) {
        DynamicRangeProfiles f2;
        boolean z3;
        int i6 = Build.VERSION.SDK_INT;
        c cVar = null;
        if (i6 >= 33 && (f2 = C1492b.f(iVar.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
            if (i6 >= 33) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC1394c.f("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", z3);
            cVar = new c((b) new c(f2));
        }
        if (cVar == null) {
            return d.f13854a;
        }
        return cVar;
    }

    public static Set e(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l4 = (Long) it.next();
            long longValue = l4.longValue();
            E e5 = (E) AbstractC1854a.f13851a.get(l4);
            AbstractC1394c.e("Dynamic range profile cannot be converted to a DynamicRange object: " + longValue, e5);
            hashSet.add(e5);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // w.b
    public Set a() {
        return e(((DynamicRangeProfiles) this.f13853a).getSupportedProfiles());
    }

    @Override // w.b
    public DynamicRangeProfiles b() {
        return (DynamicRangeProfiles) this.f13853a;
    }

    @Override // w.b
    public Set c(E e5) {
        boolean z3;
        Long a6 = AbstractC1854a.a(e5, (DynamicRangeProfiles) this.f13853a);
        if (a6 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.a("DynamicRange is not supported: " + e5, z3);
        return e(((DynamicRangeProfiles) this.f13853a).getProfileCaptureRequestConstraints(a6.longValue()));
    }

    public c(b bVar) {
        this.f13853a = bVar;
    }
}
