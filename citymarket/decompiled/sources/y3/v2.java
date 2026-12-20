package y3;

/* loaded from: classes.dex */
public final class v2 implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    public static final a f36355c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f36356a;

    /* renamed from: b, reason: collision with root package name */
    private final w2 f36357b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public v2(String str, w2 w2Var) {
        aa.k.f(str, "mServerUrl");
        aa.k.f(w2Var, "mListener");
        this.f36356a = str;
        this.f36357b = w2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w2 w2Var;
        String str;
        int i10;
        if (!u3.g0.f34461f.d()) {
            this.f36357b.a(this.f36356a, 2);
            return;
        }
        if (u3.g0.f34461f.e(u3.g0.f34456a.get().getName(), this.f36356a)) {
            w2Var = this.f36357b;
            str = this.f36356a;
            i10 = 0;
        } else {
            w2Var = this.f36357b;
            str = this.f36356a;
            i10 = 1;
        }
        w2Var.a(str, i10);
    }
}
