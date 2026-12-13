package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public String f11681a;

    /* renamed from: b, reason: collision with root package name */
    public String f11682b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f11683c;

    /* renamed from: d, reason: collision with root package name */
    public String f11684d;

    /* renamed from: e, reason: collision with root package name */
    public String f11685e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f11686f;

    /* renamed from: g, reason: collision with root package name */
    public String f11687g;

    /* renamed from: h, reason: collision with root package name */
    public String f11688h;

    public static D a(ArrayList arrayList) {
        D d4 = new D();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"url\" is null.");
        }
        d4.f11681a = str;
        d4.f11682b = (String) arrayList.get(1);
        Boolean bool = (Boolean) arrayList.get(2);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"handleCodeInApp\" is null.");
        }
        d4.f11683c = bool;
        d4.f11684d = (String) arrayList.get(3);
        d4.f11685e = (String) arrayList.get(4);
        Boolean bool2 = (Boolean) arrayList.get(5);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"androidInstallApp\" is null.");
        }
        d4.f11686f = bool2;
        d4.f11687g = (String) arrayList.get(6);
        d4.f11688h = (String) arrayList.get(7);
        return d4;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(this.f11681a);
        arrayList.add(this.f11682b);
        arrayList.add(this.f11683c);
        arrayList.add(this.f11684d);
        arrayList.add(this.f11685e);
        arrayList.add(this.f11686f);
        arrayList.add(this.f11687g);
        arrayList.add(this.f11688h);
        return arrayList;
    }
}
