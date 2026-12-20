package c9;

/* loaded from: classes3.dex */
public abstract class q {

    private static final class b extends q {

        /* renamed from: a, reason: collision with root package name */
        private final d9.b f5873a;

        private b() {
            this.f5873a = d9.b.b();
        }

        @Override // c9.q
        public d9.b a() {
            return this.f5873a;
        }

        @Override // c9.q
        public t b() {
            return t.a();
        }
    }

    static q c() {
        return new b();
    }

    public abstract d9.b a();

    public abstract t b();
}
