package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public String f11731a;

    /* renamed from: b, reason: collision with root package name */
    public String f11732b;

    /* renamed from: c, reason: collision with root package name */
    public String f11733c;

    /* renamed from: d, reason: collision with root package name */
    public String f11734d;

    /* renamed from: e, reason: collision with root package name */
    public String f11735e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f11736f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f11737g;

    /* renamed from: h, reason: collision with root package name */
    public String f11738h;

    /* renamed from: i, reason: collision with root package name */
    public String f11739i;

    /* renamed from: j, reason: collision with root package name */
    public String f11740j;

    /* renamed from: k, reason: collision with root package name */
    public Long f11741k;
    public Long l;

    public static P a(ArrayList arrayList) {
        Long valueOf;
        P p9 = new P();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"uid\" is null.");
        }
        p9.f11731a = str;
        p9.f11732b = (String) arrayList.get(1);
        p9.f11733c = (String) arrayList.get(2);
        p9.f11734d = (String) arrayList.get(3);
        p9.f11735e = (String) arrayList.get(4);
        Boolean bool = (Boolean) arrayList.get(5);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"isAnonymous\" is null.");
        }
        p9.f11736f = bool;
        Boolean bool2 = (Boolean) arrayList.get(6);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"isEmailVerified\" is null.");
        }
        p9.f11737g = bool2;
        p9.f11738h = (String) arrayList.get(7);
        p9.f11739i = (String) arrayList.get(8);
        p9.f11740j = (String) arrayList.get(9);
        Object obj = arrayList.get(10);
        Long l = null;
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        p9.f11741k = valueOf;
        Object obj2 = arrayList.get(11);
        if (obj2 != null) {
            l = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
        }
        p9.l = l;
        return p9;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(this.f11731a);
        arrayList.add(this.f11732b);
        arrayList.add(this.f11733c);
        arrayList.add(this.f11734d);
        arrayList.add(this.f11735e);
        arrayList.add(this.f11736f);
        arrayList.add(this.f11737g);
        arrayList.add(this.f11738h);
        arrayList.add(this.f11739i);
        arrayList.add(this.f11740j);
        arrayList.add(this.f11741k);
        arrayList.add(this.l);
        return arrayList;
    }
}
