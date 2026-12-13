package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public String f11746a;

    /* renamed from: b, reason: collision with root package name */
    public Long f11747b;

    /* renamed from: c, reason: collision with root package name */
    public Long f11748c;

    /* renamed from: d, reason: collision with root package name */
    public String f11749d;

    /* renamed from: e, reason: collision with root package name */
    public String f11750e;

    /* renamed from: f, reason: collision with root package name */
    public String f11751f;

    public static S a(ArrayList arrayList) {
        Long valueOf;
        S s5 = new S();
        s5.f11746a = (String) arrayList.get(0);
        Object obj = arrayList.get(1);
        Long l = null;
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"timeout\" is null.");
        }
        s5.f11747b = valueOf;
        Object obj2 = arrayList.get(2);
        if (obj2 != null) {
            l = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
        }
        s5.f11748c = l;
        s5.f11749d = (String) arrayList.get(3);
        s5.f11750e = (String) arrayList.get(4);
        s5.f11751f = (String) arrayList.get(5);
        return s5;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(this.f11746a);
        arrayList.add(this.f11747b);
        arrayList.add(this.f11748c);
        arrayList.add(this.f11749d);
        arrayList.add(this.f11750e);
        arrayList.add(this.f11751f);
        return arrayList;
    }
}
