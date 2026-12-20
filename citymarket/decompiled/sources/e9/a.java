package e9;

import c9.n;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final b f27364a = new b();

    private static final class b extends a {
        private b() {
        }

        @Override // e9.a
        public void a(n nVar, Object obj, c cVar) {
            b9.b.b(nVar, "spanContext");
            b9.b.b(obj, "carrier");
            b9.b.b(cVar, "setter");
        }
    }

    public static abstract class c {
        public abstract void put(Object obj, String str, String str2);
    }

    public abstract void a(n nVar, Object obj, c cVar);
}
