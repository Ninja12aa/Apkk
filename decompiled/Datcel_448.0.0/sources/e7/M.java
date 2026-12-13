package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public Long f11721a;

    /* renamed from: b, reason: collision with root package name */
    public Long f11722b;

    /* renamed from: c, reason: collision with root package name */
    public Long f11723c;

    /* renamed from: d, reason: collision with root package name */
    public String f11724d;

    /* renamed from: e, reason: collision with root package name */
    public String f11725e;

    public static M a(ArrayList arrayList) {
        Long valueOf;
        Long valueOf2;
        M m = new M();
        Object obj = arrayList.get(0);
        Long l = null;
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        m.f11721a = valueOf;
        Object obj2 = arrayList.get(1);
        if (obj2 == null) {
            valueOf2 = null;
        } else {
            valueOf2 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
        }
        m.f11722b = valueOf2;
        Object obj3 = arrayList.get(2);
        if (obj3 != null) {
            l = Long.valueOf(obj3 instanceof Integer ? ((Integer) obj3).intValue() : ((Long) obj3).longValue());
        }
        m.f11723c = l;
        m.f11724d = (String) arrayList.get(3);
        String str = (String) arrayList.get(4);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"secretKey\" is null.");
        }
        m.f11725e = str;
        return m;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f11721a);
        arrayList.add(this.f11722b);
        arrayList.add(this.f11723c);
        arrayList.add(this.f11724d);
        arrayList.add(this.f11725e);
        return arrayList;
    }
}
