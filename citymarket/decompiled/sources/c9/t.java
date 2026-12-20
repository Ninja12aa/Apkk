package c9;

import c9.m;

/* loaded from: classes3.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final b f5880a = new b();

    private static final class b extends t {
        private b() {
        }

        @Override // c9.t
        public m c(String str, l lVar) {
            return m.a.c(str, lVar);
        }
    }

    protected t() {
    }

    static t a() {
        return f5880a;
    }

    public final m b(String str) {
        return c(str, i.a());
    }

    public abstract m c(String str, l lVar);

    public final z8.a d(l lVar) {
        return i.b((l) b9.b.b(lVar, "span"), false);
    }
}
