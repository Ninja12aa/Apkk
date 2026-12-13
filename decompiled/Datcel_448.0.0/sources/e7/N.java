package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public O f11726a;

    /* renamed from: b, reason: collision with root package name */
    public E f11727b;

    /* renamed from: c, reason: collision with root package name */
    public F f11728c;

    public static N a(ArrayList arrayList) {
        N n2 = new N();
        n2.f11726a = (O) arrayList.get(0);
        n2.f11727b = (E) arrayList.get(1);
        n2.f11728c = (F) arrayList.get(2);
        return n2;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(this.f11726a);
        arrayList.add(this.f11727b);
        arrayList.add(this.f11728c);
        return arrayList;
    }
}
