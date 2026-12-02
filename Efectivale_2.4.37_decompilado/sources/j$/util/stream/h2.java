package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class h2 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f12639a;

    /* renamed from: b, reason: collision with root package name */
    public final e2 f12640b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12641c;

    @Override // j$.util.stream.e2
    public final int o() {
        return 2;
    }

    public h2(e2 e2Var, e2 e2Var2) {
        this.f12639a = e2Var;
        this.f12640b = e2Var2;
        this.f12641c = e2Var2.count() + e2Var.count();
    }

    @Override // j$.util.stream.e2
    public final e2 a(int i6) {
        if (i6 == 0) {
            return this.f12639a;
        }
        if (i6 == 1) {
            return this.f12640b;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.e2
    public final long count() {
        return this.f12641c;
    }

    @Override // j$.util.stream.e2
    public /* bridge */ /* synthetic */ d2 a(int i6) {
        return (d2) a(i6);
    }
}
