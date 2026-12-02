package i4;

import G5.i;
import c4.C0781a;
import f4.C0959a;
import h4.C1037a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final C0959a f7741a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7742b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedHashSet f7743c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f7744d;

    public b(C0959a c0959a) {
        this.f7741a = c0959a;
        this.f7742b = 0;
    }

    public final void a(double d6, double d7, a aVar) {
        int i6;
        ArrayList arrayList = this.f7744d;
        C0959a c0959a = this.f7741a;
        if (arrayList != null) {
            double d8 = c0959a.f7495f;
            double d9 = c0959a.f7494e;
            if (d7 < d8) {
                if (d6 < d9) {
                    ((b) arrayList.get(0)).a(d6, d7, aVar);
                    return;
                } else {
                    ((b) arrayList.get(1)).a(d6, d7, aVar);
                    return;
                }
            }
            if (d6 < d9) {
                ((b) arrayList.get(2)).a(d6, d7, aVar);
                return;
            } else {
                ((b) arrayList.get(3)).a(d6, d7, aVar);
                return;
            }
        }
        if (this.f7743c == null) {
            this.f7743c = new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet = this.f7743c;
        i.c(linkedHashSet);
        linkedHashSet.add(aVar);
        LinkedHashSet linkedHashSet2 = this.f7743c;
        i.c(linkedHashSet2);
        if (linkedHashSet2.size() > 50 && (i6 = this.f7742b) < 40) {
            ArrayList arrayList2 = new ArrayList(4);
            this.f7744d = arrayList2;
            int i7 = i6 + 1;
            arrayList2.add(new b(new C0959a(c0959a.f7490a, c0959a.f7494e, c0959a.f7492c, c0959a.f7495f), i7));
            ArrayList arrayList3 = this.f7744d;
            i.c(arrayList3);
            arrayList3.add(new b(new C0959a(c0959a.f7494e, c0959a.f7491b, c0959a.f7492c, c0959a.f7495f), i7));
            ArrayList arrayList4 = this.f7744d;
            i.c(arrayList4);
            arrayList4.add(new b(new C0959a(c0959a.f7490a, c0959a.f7494e, c0959a.f7495f, c0959a.f7493d), i7));
            ArrayList arrayList5 = this.f7744d;
            i.c(arrayList5);
            arrayList5.add(new b(new C0959a(c0959a.f7494e, c0959a.f7491b, c0959a.f7495f, c0959a.f7493d), i7));
            LinkedHashSet<a> linkedHashSet3 = this.f7743c;
            this.f7743c = null;
            if (linkedHashSet3 != null) {
                for (a aVar2 : linkedHashSet3) {
                    a(aVar2.a().f7677a, aVar2.a().f7678b, aVar2);
                }
            }
        }
    }

    public final boolean b(double d6, double d7, C0781a c0781a) {
        ArrayList arrayList = this.f7744d;
        if (arrayList != null) {
            C0959a c0959a = this.f7741a;
            double d8 = c0959a.f7495f;
            double d9 = c0959a.f7494e;
            if (d7 < d8) {
                if (d6 < d9) {
                    return ((b) arrayList.get(0)).b(d6, d7, c0781a);
                }
                return ((b) arrayList.get(1)).b(d6, d7, c0781a);
            }
            if (d6 < d9) {
                return ((b) arrayList.get(2)).b(d6, d7, c0781a);
            }
            return ((b) arrayList.get(3)).b(d6, d7, c0781a);
        }
        LinkedHashSet linkedHashSet = this.f7743c;
        if (linkedHashSet == null) {
            return false;
        }
        return linkedHashSet.remove(c0781a);
    }

    public final void c(C0959a c0959a, ArrayList arrayList) {
        C0959a c0959a2 = this.f7741a;
        if (c0959a2.b(c0959a)) {
            ArrayList arrayList2 = this.f7744d;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).c(c0959a, arrayList);
                }
                return;
            }
            LinkedHashSet<a> linkedHashSet = this.f7743c;
            if (linkedHashSet != null) {
                if (c0959a2.f7490a >= c0959a.f7490a && c0959a2.f7491b <= c0959a.f7491b && c0959a2.f7492c >= c0959a.f7492c && c0959a2.f7493d <= c0959a.f7493d) {
                    i.c(linkedHashSet);
                    arrayList.addAll(linkedHashSet);
                    return;
                }
                i.c(linkedHashSet);
                for (a aVar : linkedHashSet) {
                    C1037a a6 = aVar.a();
                    i.f("point", a6);
                    if (c0959a.a(a6.f7677a, a6.f7678b)) {
                        arrayList.add(aVar);
                    }
                }
            }
        }
    }

    public b(C0959a c0959a, int i6) {
        this.f7741a = c0959a;
        this.f7742b = i6;
    }
}
