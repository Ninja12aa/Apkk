package e7;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f11689a;

    /* renamed from: b, reason: collision with root package name */
    public String f11690b;

    /* renamed from: c, reason: collision with root package name */
    public String f11691c;

    /* renamed from: d, reason: collision with root package name */
    public String f11692d;

    /* renamed from: e, reason: collision with root package name */
    public Map f11693e;

    public static E a(ArrayList arrayList) {
        E e9 = new E();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"isNewUser\" is null.");
        }
        e9.f11689a = bool;
        e9.f11690b = (String) arrayList.get(1);
        e9.f11691c = (String) arrayList.get(2);
        e9.f11692d = (String) arrayList.get(3);
        e9.f11693e = (Map) arrayList.get(4);
        return e9;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f11689a);
        arrayList.add(this.f11690b);
        arrayList.add(this.f11691c);
        arrayList.add(this.f11692d);
        arrayList.add(this.f11693e);
        return arrayList;
    }
}
