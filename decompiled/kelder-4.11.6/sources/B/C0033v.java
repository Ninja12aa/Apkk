package B;

import D.C0090k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: B.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0033v {

    /* renamed from: b, reason: collision with root package name */
    public static final C0033v f286b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0033v f287c;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f288a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C0090k0(0));
        f286b = new C0033v(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C0090k0(1));
        f287c = new C0033v(linkedHashSet2);
    }

    public C0033v(LinkedHashSet linkedHashSet) {
        this.f288a = linkedHashSet;
    }

    public final List a(ArrayList arrayList) {
        List arrayList2 = new ArrayList(arrayList);
        Iterator it = this.f288a.iterator();
        while (it.hasNext()) {
            arrayList2 = ((InterfaceC0031t) it.next()).a(Collections.unmodifiableList(arrayList2));
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Iterator it = this.f288a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            InterfaceC0031t interfaceC0031t = (InterfaceC0031t) it.next();
            if (interfaceC0031t instanceof C0090k0) {
                Integer valueOf = Integer.valueOf(((C0090k0) interfaceC0031t).f1129b);
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public final D.F c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((D.F) it.next()).k());
        }
        List a3 = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            D.F f6 = (D.F) it2.next();
            if (a3.contains(f6.k())) {
                linkedHashSet2.add(f6);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (D.F) it3.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
