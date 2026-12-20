package qb;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private final int f33084a;

    /* renamed from: b, reason: collision with root package name */
    private e f33085b = null;

    /* renamed from: c, reason: collision with root package name */
    private e f33086c = null;

    /* renamed from: d, reason: collision with root package name */
    private e f33087d = null;

    /* renamed from: e, reason: collision with root package name */
    private int f33088e = -1;

    /* renamed from: f, reason: collision with root package name */
    private boolean f33089f = false;

    public d(int i10) {
        this.f33084a = i10;
    }

    protected abstract void a(e eVar);

    protected abstract void b(e eVar);

    public final e c() {
        if (this.f33085b == null) {
            e eVar = new e(this.f33088e);
            this.f33085b = eVar;
            a(eVar);
        }
        return this.f33085b;
    }

    public boolean d() {
        return this.f33089f;
    }

    public abstract boolean e();

    public final e f() {
        if (this.f33087d == null) {
            e eVar = new e(this.f33088e);
            this.f33087d = eVar;
            b(eVar);
        }
        return this.f33087d;
    }

    public void g(boolean z10) {
        this.f33089f = z10;
    }

    public final void h(int i10) {
        this.f33088e = i10;
    }

    public final int i() {
        return this.f33084a;
    }
}
