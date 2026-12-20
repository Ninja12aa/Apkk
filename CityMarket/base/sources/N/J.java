package N;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class J implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f4745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.a f4746b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h0.b.a<Void> f4749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0.b.a<Void> f4750f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R.b f4753i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4751g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4752h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0.b.d f4747c = p111h0.b.a(new B.q(this, 7));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0.b.d f4748d = p111h0.b.a(new B.r(this, 2));

    public J(S s10, S.a aVar) {
        this.f4745a = s10;
        this.f4746b = aVar;
    }

    public final void a() {
        S s10 = this.f4745a;
        if (!s10.m() || s10.l()) {
            if (!s10.m()) {
                D0.f.g("The callback can only complete once.", !this.f4748d.f28629b.isDone());
            }
            this.f4750f.a(null);
        }
    }

    public final void b() {
        Q.q.a();
        if (this.f4751g || this.f4752h) {
            return;
        }
        this.f4752h = true;
        S s10 = this.f4745a;
        s10.d();
        s10.f();
    }
}
