package a1;

/* renamed from: a1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0354f implements C {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0357i f8333a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8334b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8335c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8336d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8337e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8338f;

    public C0354f(InterfaceC0357i interfaceC0357i, long j9, long j10, long j11, long j12, long j13) {
        this.f8333a = interfaceC0357i;
        this.f8334b = j9;
        this.f8335c = j10;
        this.f8336d = j11;
        this.f8337e = j12;
        this.f8338f = j13;
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    @Override // a1.C
    public final B h(long j9) {
        D d4 = new D(j9, C0356h.a(this.f8333a.a(j9), 0L, this.f8335c, this.f8336d, this.f8337e, this.f8338f));
        return new B(d4, d4);
    }

    @Override // a1.C
    public final long k() {
        return this.f8334b;
    }
}
