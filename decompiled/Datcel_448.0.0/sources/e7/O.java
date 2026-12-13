package e7;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public P f11729a;

    /* renamed from: b, reason: collision with root package name */
    public List f11730b;

    public static O a(ArrayList arrayList) {
        O o8 = new O();
        P p9 = (P) arrayList.get(0);
        if (p9 == null) {
            throw new IllegalStateException("Nonnull field \"userInfo\" is null.");
        }
        o8.f11729a = p9;
        List list = (List) arrayList.get(1);
        if (list == null) {
            throw new IllegalStateException("Nonnull field \"providerData\" is null.");
        }
        o8.f11730b = list;
        return o8;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f11729a);
        arrayList.add(this.f11730b);
        return arrayList;
    }
}
