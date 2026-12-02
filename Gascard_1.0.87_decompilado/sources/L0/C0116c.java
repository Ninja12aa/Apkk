package L0;

import B.AbstractC0025m0;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0116c extends r {

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f1789e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f1790f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f1791g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f1792h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f1793i;
    public ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f1794k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f1795l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f1796m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f1797n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f1798o;

    public static void c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size < 0) {
        } else {
            throw AbstractC0025m0.g(arrayList, size);
        }
    }

    @Override // L0.r
    public final void a() {
        ArrayList arrayList = this.f1793i;
        ArrayList arrayList2 = this.j;
        ArrayList arrayList3 = this.f1790f;
        ArrayList arrayList4 = this.f1794k;
        ArrayList arrayList5 = this.f1792h;
        ArrayList arrayList6 = this.f1789e;
        ArrayList arrayList7 = this.f1791g;
        int size = arrayList7.size() - 1;
        if (size < 0) {
            for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
                if (arrayList6.get(size2) == null) {
                    if (this.f1846a == null) {
                        arrayList6.remove(size2);
                    } else {
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
            int size3 = arrayList3.size() - 1;
            if (size3 < 0) {
                int size4 = arrayList5.size() - 1;
                if (size4 < 0) {
                    arrayList5.clear();
                    if (!b()) {
                        return;
                    }
                    for (int size5 = arrayList2.size() - 1; size5 >= 0; size5--) {
                        ArrayList arrayList8 = (ArrayList) arrayList2.get(size5);
                        int size6 = arrayList8.size() - 1;
                        if (size6 >= 0) {
                            AbstractC0025m0.x(arrayList8.get(size6));
                            throw null;
                        }
                    }
                    for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                        ArrayList arrayList9 = (ArrayList) arrayList.get(size7);
                        int size8 = arrayList9.size() - 1;
                        if (size8 >= 0) {
                            throw AbstractC0025m0.g(arrayList9, size8);
                        }
                    }
                    for (int size9 = arrayList4.size() - 1; size9 >= 0; size9--) {
                        ArrayList arrayList10 = (ArrayList) arrayList4.get(size9);
                        int size10 = arrayList10.size() - 1;
                        if (size10 >= 0) {
                            AbstractC0025m0.x(arrayList10.get(size10));
                            throw null;
                        }
                    }
                    c(this.f1797n);
                    c(this.f1796m);
                    c(this.f1795l);
                    c(this.f1798o);
                    ArrayList arrayList11 = this.f1847b;
                    if (arrayList11.size() <= 0) {
                        arrayList11.clear();
                        return;
                    }
                    throw AbstractC0025m0.g(arrayList11, 0);
                }
                AbstractC0025m0.x(arrayList5.get(size4));
                throw null;
            }
            throw AbstractC0025m0.g(arrayList3, size3);
        }
        AbstractC0025m0.x(arrayList7.get(size));
        throw null;
    }

    @Override // L0.r
    public final boolean b() {
        if (this.f1790f.isEmpty() && this.f1792h.isEmpty() && this.f1791g.isEmpty() && this.f1789e.isEmpty() && this.f1796m.isEmpty() && this.f1797n.isEmpty() && this.f1795l.isEmpty() && this.f1798o.isEmpty() && this.j.isEmpty() && this.f1793i.isEmpty() && this.f1794k.isEmpty()) {
            return false;
        }
        return true;
    }
}
