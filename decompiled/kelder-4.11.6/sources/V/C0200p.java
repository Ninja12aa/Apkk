package V;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: V.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0200p {

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f3391b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f3392c;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f3393a = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        f3391b = hashMap;
        hashMap.put(C0192h.f3347g, Range.create(2160, 4319));
        hashMap.put(C0192h.f3346f, Range.create(1080, 1439));
        hashMap.put(C0192h.f3345e, Range.create(720, 1079));
        hashMap.put(C0192h.f3344d, Range.create(241, 719));
        HashMap hashMap2 = new HashMap();
        f3392c = hashMap2;
        hashMap2.put(0, F.b.f1422a);
        hashMap2.put(1, F.b.f1424c);
    }

    public C0200p(List list, HashMap hashMap) {
        HashMap hashMap2;
        Integer num;
        C0192h c0192h;
        HashMap hashMap3 = f3391b;
        Iterator it = hashMap3.keySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap2 = f3392c;
            if (!hasNext) {
                break;
            }
            C0192h c0192h2 = (C0192h) it.next();
            this.f3393a.put(new C0191g(c0192h2, -1), new ArrayList());
            Iterator it2 = hashMap2.keySet().iterator();
            while (it2.hasNext()) {
                this.f3393a.put(new C0191g(c0192h2, ((Integer) it2.next()).intValue()), new ArrayList());
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list2 = (List) this.f3393a.get(new C0191g((C0192h) entry.getKey(), -1));
            Objects.requireNonNull(list2);
            list2.add((Size) entry.getValue());
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Size size = (Size) it3.next();
            Iterator it4 = hashMap3.entrySet().iterator();
            while (true) {
                num = null;
                if (!it4.hasNext()) {
                    c0192h = null;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it4.next();
                if (((Range) entry2.getValue()).contains((Range) Integer.valueOf(size.getHeight()))) {
                    c0192h = (C0192h) entry2.getKey();
                    break;
                }
            }
            if (c0192h != null) {
                Iterator it5 = hashMap2.entrySet().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it5.next();
                    if (F.b.a(size, (Rational) entry3.getValue(), L.b.f2323b)) {
                        num = (Integer) entry3.getKey();
                        break;
                    }
                }
                if (num != null) {
                    List list3 = (List) this.f3393a.get(new C0191g(c0192h, num.intValue()));
                    Objects.requireNonNull(list3);
                    list3.add(size);
                }
            }
        }
        for (Map.Entry entry4 : this.f3393a.entrySet()) {
            Size size2 = (Size) hashMap.get(((C0191g) entry4.getKey()).f3342a);
            if (size2 != null) {
                Size size3 = L.b.f2322a;
                Collections.sort((List) entry4.getValue(), new C0199o(size2.getHeight() * size2.getWidth(), 0));
            }
        }
    }
}
