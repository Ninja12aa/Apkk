package p;

import java.util.HashMap;

/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1669a extends f {

    /* renamed from: W, reason: collision with root package name */
    public final HashMap f11456W = new HashMap();

    @Override // p.f
    public final C1671c a(Object obj) {
        return (C1671c) this.f11456W.get(obj);
    }

    @Override // p.f
    public final Object b(Object obj, Object obj2) {
        C1671c a3 = a(obj);
        if (a3 != null) {
            return a3.f11461T;
        }
        HashMap hashMap = this.f11456W;
        C1671c c1671c = new C1671c(obj, obj2);
        this.f11470V++;
        C1671c c1671c2 = this.f11468T;
        if (c1671c2 == null) {
            this.f11467S = c1671c;
            this.f11468T = c1671c;
        } else {
            c1671c2.f11462U = c1671c;
            c1671c.f11463V = c1671c2;
            this.f11468T = c1671c;
        }
        hashMap.put(obj, c1671c);
        return null;
    }

    @Override // p.f
    public final Object c(Object obj) {
        Object c6 = super.c(obj);
        this.f11456W.remove(obj);
        return c6;
    }
}
