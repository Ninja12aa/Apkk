package V;

import B.B0;
import D.InterfaceC0070a0;
import a0.AbstractC0599a;
import android.util.Size;
import e0.C1278a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class F implements I {

    /* renamed from: b, reason: collision with root package name */
    public final C1278a f3276b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3277c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f3278d = new HashMap();

    public F(D.D d4) {
        InterfaceC0070a0 i5 = d4.i();
        B.D d6 = AbstractC0599a.f5117a;
        B0 b02 = new B0(new U.g(d6, d4, i5), d6);
        Iterator it = d4.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            B.E e6 = (B.E) it.next();
            if (Integer.valueOf(e6.f77a).equals(3) && e6.f78b == 10) {
                b02 = new B0(b02);
                break;
            }
        }
        this.f3276b = new C1278a(d6, d4, b02);
        for (B.E e7 : d4.a()) {
            C0197m c0197m = new C0197m(new B0(this.f3276b, e7));
            if (!new ArrayList(c0197m.f3383a.keySet()).isEmpty()) {
                this.f3277c.put(e7, c0197m);
            }
        }
        d4.e();
    }

    @Override // V.I
    public final ArrayList a(B.E e6) {
        C0197m d4 = d(e6);
        return d4 == null ? new ArrayList() : new ArrayList(d4.f3383a.keySet());
    }

    @Override // V.I
    public final X.a b(Size size, B.E e6) {
        Object value;
        X.a aVar = null;
        C0197m d4 = d(e6);
        if (d4 == null) {
            return null;
        }
        TreeMap treeMap = d4.f3384b;
        Size size2 = L.b.f2322a;
        Map.Entry ceilingEntry = treeMap.ceilingEntry(size);
        if (ceilingEntry != null) {
            value = ceilingEntry.getValue();
        } else {
            Map.Entry floorEntry = treeMap.floorEntry(size);
            value = floorEntry != null ? floorEntry.getValue() : null;
        }
        C0192h c0192h = (C0192h) value;
        if (c0192h == null) {
            c0192h = C0192h.j;
        }
        B5.a.b("CapabilitiesByQuality", "Using supported quality of " + c0192h + " for size " + size);
        if (c0192h == C0192h.j || (aVar = d4.a(c0192h)) != null) {
            return aVar;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    @Override // V.I
    public final X.a c(C0192h c0192h, B.E e6) {
        C0197m d4 = d(e6);
        if (d4 == null) {
            return null;
        }
        return d4.a(c0192h);
    }

    public final C0197m d(B.E e6) {
        Object obj;
        boolean z2;
        boolean b2 = e6.b();
        HashMap hashMap = this.f3277c;
        if (b2) {
            return (C0197m) hashMap.get(e6);
        }
        HashMap hashMap2 = this.f3278d;
        if (hashMap2.containsKey(e6)) {
            return (C0197m) hashMap2.get(e6);
        }
        Set fullySpecifiedDynamicRanges = hashMap.keySet();
        kotlin.jvm.internal.l.f(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (e6.b()) {
            z2 = fullySpecifiedDynamicRanges.contains(e6);
        } else {
            Iterator it = fullySpecifiedDynamicRanges.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                B.E e7 = (B.E) obj;
                v0.e.g(e7.b(), "Fully specified range is not actually fully specified.");
                int i5 = e6.f78b;
                if (i5 == 0 || i5 == e7.f78b) {
                    v0.e.g(e7.b(), "Fully specified range is not actually fully specified.");
                    int i6 = e6.f77a;
                    if (i6 != 0) {
                        int i7 = e7.f77a;
                        if ((i6 == 2 && i7 != 1) || i6 == i7) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            z2 = obj != null;
        }
        C0197m c0197m = z2 ? new C0197m(new B0(this.f3276b, e6)) : null;
        hashMap2.put(e6, c0197m);
        return c0197m;
    }
}
