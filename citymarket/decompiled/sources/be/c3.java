package be;

/* loaded from: classes3.dex */
class c3 {

    /* renamed from: a, reason: collision with root package name */
    private ThreadLocal f5372a = new ThreadLocal();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private b3 f5373a;

        /* renamed from: b, reason: collision with root package name */
        private int f5374b;

        public a(boolean z10) {
            this.f5373a = new b3(z10);
        }

        public int a() {
            int i10 = this.f5374b - 1;
            this.f5374b = i10;
            return i10;
        }

        public b3 b() {
            int i10 = this.f5374b;
            if (i10 >= 0) {
                this.f5374b = i10 + 1;
            }
            return this.f5373a;
        }
    }

    private b3 b(boolean z10) {
        a aVar = new a(z10);
        this.f5372a.set(aVar);
        return aVar.b();
    }

    public void a() {
        a aVar = (a) this.f5372a.get();
        if (aVar == null) {
            throw new l2("Session does not exist", new Object[0]);
        }
        if (aVar.a() == 0) {
            this.f5372a.remove();
        }
    }

    public b3 c(boolean z10) {
        a aVar = (a) this.f5372a.get();
        return aVar != null ? aVar.b() : b(z10);
    }
}
