package B;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public J3.c f111a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f112b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f113c = new ArrayList();

    static {
        Arrays.asList(1, 2, 4, 3, 7);
    }

    public final void a(G0 g02) {
        this.f112b.add(g02);
    }

    public final B0 b() {
        ArrayList arrayList = this.f112b;
        v0.e.b(!arrayList.isEmpty(), "UseCase must not be empty.");
        ArrayList arrayList2 = this.f113c;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            throw AbstractC0020i.h(it);
        }
        return new B0(this.f111a, arrayList, arrayList2, 1);
    }
}
