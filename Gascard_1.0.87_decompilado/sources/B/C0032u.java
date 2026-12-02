package B;

import H.C0084k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0032u {

    /* renamed from: b, reason: collision with root package name */
    public static final C0032u f315b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0032u f316c;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f317a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C0084k0(0));
        f315b = new C0032u(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C0084k0(1));
        f316c = new C0032u(linkedHashSet2);
    }

    public C0032u(LinkedHashSet linkedHashSet) {
        this.f317a = linkedHashSet;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator it = this.f317a.iterator();
        while (it.hasNext()) {
            InterfaceC0030s interfaceC0030s = (InterfaceC0030s) it.next();
            List<H.C> unmodifiableList = Collections.unmodifiableList(arrayList2);
            C0084k0 c0084k0 = (C0084k0) interfaceC0030s;
            c0084k0.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (H.C c6 : unmodifiableList) {
                AbstractC1394c.a("The camera info doesn't contain internal implementation.", c6 instanceof H.C);
                if (c6.c() == c0084k0.f1336b) {
                    arrayList3.add(c6);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Iterator it = this.f317a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            InterfaceC0030s interfaceC0030s = (InterfaceC0030s) it.next();
            if (interfaceC0030s instanceof C0084k0) {
                Integer valueOf = Integer.valueOf(((C0084k0) interfaceC0030s).f1336b);
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public final H.E c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((H.E) it.next()).a());
        }
        ArrayList a6 = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            H.E e5 = (H.E) it2.next();
            if (a6.contains(e5.a())) {
                linkedHashSet2.add(e5);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (H.E) it3.next();
        }
        StringBuilder sb = new StringBuilder("Cams:");
        sb.append(linkedHashSet.size());
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            H.C m6 = ((H.E) it4.next()).m();
            sb.append(" Id:" + m6.d() + "  Lens:" + m6.c());
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        LinkedHashSet linkedHashSet3 = this.f317a;
        sb3.append("PhyId:null  Filters:" + linkedHashSet3.size());
        Iterator it5 = linkedHashSet3.iterator();
        while (it5.hasNext()) {
            InterfaceC0030s interfaceC0030s = (InterfaceC0030s) it5.next();
            sb3.append(" Id:");
            interfaceC0030s.getClass();
            sb3.append(InterfaceC0030s.f303a);
            if (interfaceC0030s instanceof C0084k0) {
                sb3.append(" LensFilter:");
                sb3.append(((C0084k0) interfaceC0030s).f1336b);
            }
        }
        throw new IllegalArgumentException("No available camera can be found. " + sb2 + " " + sb3.toString());
    }
}
