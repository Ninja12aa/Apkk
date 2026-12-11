package E3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final B3.a f1416a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1417b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedHashSet f1418c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f1419d;

    public b(B3.a aVar) {
        this.f1416a = aVar;
        this.f1417b = 0;
    }

    public final void a(double d4, double d6, a aVar) {
        int i5;
        ArrayList arrayList = this.f1419d;
        B3.a aVar2 = this.f1416a;
        if (arrayList != null) {
            double d7 = aVar2.f386f;
            double d8 = aVar2.f385e;
            if (d6 < d7) {
                if (d4 < d8) {
                    ((b) arrayList.get(0)).a(d4, d6, aVar);
                    return;
                } else {
                    ((b) arrayList.get(1)).a(d4, d6, aVar);
                    return;
                }
            }
            if (d4 < d8) {
                ((b) arrayList.get(2)).a(d4, d6, aVar);
                return;
            } else {
                ((b) arrayList.get(3)).a(d4, d6, aVar);
                return;
            }
        }
        if (this.f1418c == null) {
            this.f1418c = new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet = this.f1418c;
        l.c(linkedHashSet);
        linkedHashSet.add(aVar);
        LinkedHashSet linkedHashSet2 = this.f1418c;
        l.c(linkedHashSet2);
        if (linkedHashSet2.size() <= 50 || (i5 = this.f1417b) >= 40) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(4);
        this.f1419d = arrayList2;
        int i6 = i5 + 1;
        arrayList2.add(new b(new B3.a(aVar2.f381a, aVar2.f385e, aVar2.f383c, aVar2.f386f), i6));
        ArrayList arrayList3 = this.f1419d;
        l.c(arrayList3);
        arrayList3.add(new b(new B3.a(aVar2.f385e, aVar2.f382b, aVar2.f383c, aVar2.f386f), i6));
        ArrayList arrayList4 = this.f1419d;
        l.c(arrayList4);
        arrayList4.add(new b(new B3.a(aVar2.f381a, aVar2.f385e, aVar2.f386f, aVar2.f384d), i6));
        ArrayList arrayList5 = this.f1419d;
        l.c(arrayList5);
        arrayList5.add(new b(new B3.a(aVar2.f385e, aVar2.f382b, aVar2.f386f, aVar2.f384d), i6));
        LinkedHashSet<a> linkedHashSet3 = this.f1418c;
        this.f1418c = null;
        if (linkedHashSet3 != null) {
            for (a aVar3 : linkedHashSet3) {
                a(aVar3.a().f1210a, aVar3.a().f1211b, aVar3);
            }
        }
    }

    public final void b(y3.a aVar) {
        D3.a aVar2 = aVar.f12656b;
        if (this.f1416a.a(aVar2.f1210a, aVar2.f1211b)) {
            c(aVar2.f1210a, aVar2.f1211b, aVar);
        }
    }

    public final boolean c(double d4, double d6, y3.a aVar) {
        ArrayList arrayList = this.f1419d;
        if (arrayList != null) {
            B3.a aVar2 = this.f1416a;
            double d7 = aVar2.f386f;
            double d8 = aVar2.f385e;
            return d6 < d7 ? d4 < d8 ? ((b) arrayList.get(0)).c(d4, d6, aVar) : ((b) arrayList.get(1)).c(d4, d6, aVar) : d4 < d8 ? ((b) arrayList.get(2)).c(d4, d6, aVar) : ((b) arrayList.get(3)).c(d4, d6, aVar);
        }
        LinkedHashSet linkedHashSet = this.f1418c;
        if (linkedHashSet == null) {
            return false;
        }
        return linkedHashSet.remove(aVar);
    }

    public final void d(B3.a aVar, ArrayList arrayList) {
        B3.a aVar2 = this.f1416a;
        if (aVar2.b(aVar)) {
            ArrayList arrayList2 = this.f1419d;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).d(aVar, arrayList);
                }
                return;
            }
            LinkedHashSet<a> linkedHashSet = this.f1418c;
            if (linkedHashSet != null) {
                if (aVar2.f381a >= aVar.f381a && aVar2.f382b <= aVar.f382b && aVar2.f383c >= aVar.f383c && aVar2.f384d <= aVar.f384d) {
                    l.c(linkedHashSet);
                    arrayList.addAll(linkedHashSet);
                    return;
                }
                l.c(linkedHashSet);
                for (a aVar3 : linkedHashSet) {
                    D3.a point = aVar3.a();
                    l.f(point, "point");
                    if (aVar.a(point.f1210a, point.f1211b)) {
                        arrayList.add(aVar3);
                    }
                }
            }
        }
    }

    public b(B3.a aVar, int i5) {
        this.f1416a = aVar;
        this.f1417b = i5;
    }
}
