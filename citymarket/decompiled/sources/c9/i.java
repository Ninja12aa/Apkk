package c9;

/* loaded from: classes3.dex */
abstract class i {

    private static final class b implements z8.a {

        /* renamed from: a, reason: collision with root package name */
        private final y8.b f5813a;

        /* renamed from: b, reason: collision with root package name */
        private final l f5814b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f5815c;

        private b(l lVar, boolean z10) {
            this.f5814b = lVar;
            this.f5815c = z10;
            this.f5813a = y8.b.g().p(f9.a.f27849a, lVar).c();
        }

        @Override // z8.a, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            y8.b.g().h(this.f5813a);
            if (this.f5815c) {
                this.f5814b.d();
            }
        }
    }

    static l a() {
        return (l) f9.a.f27849a.a();
    }

    static z8.a b(l lVar, boolean z10) {
        return new b(lVar, z10);
    }
}
