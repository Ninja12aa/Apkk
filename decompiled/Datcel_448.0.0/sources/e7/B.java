package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public int f11677a;

    /* renamed from: b, reason: collision with root package name */
    public C f11678b;

    public static B a(ArrayList arrayList) {
        B b9 = new B();
        int i9 = B.j.e(7)[((Integer) arrayList.get(0)).intValue()];
        if (i9 == 0) {
            throw new IllegalStateException("Nonnull field \"operation\" is null.");
        }
        b9.f11677a = i9;
        C c3 = (C) arrayList.get(1);
        if (c3 == null) {
            throw new IllegalStateException("Nonnull field \"data\" is null.");
        }
        b9.f11678b = c3;
        return b9;
    }
}
