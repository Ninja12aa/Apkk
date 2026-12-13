package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public String f11694a;

    /* renamed from: b, reason: collision with root package name */
    public String f11695b;

    /* renamed from: c, reason: collision with root package name */
    public Long f11696c;

    /* renamed from: d, reason: collision with root package name */
    public String f11697d;

    public static F a(ArrayList arrayList) {
        Long valueOf;
        F f9 = new F();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"providerId\" is null.");
        }
        f9.f11694a = str;
        String str2 = (String) arrayList.get(1);
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"signInMethod\" is null.");
        }
        f9.f11695b = str2;
        Object obj = arrayList.get(2);
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"nativeId\" is null.");
        }
        f9.f11696c = valueOf;
        f9.f11697d = (String) arrayList.get(3);
        return f9;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(this.f11694a);
        arrayList.add(this.f11695b);
        arrayList.add(this.f11696c);
        arrayList.add(this.f11697d);
        return arrayList;
    }
}
