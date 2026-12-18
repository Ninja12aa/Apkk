package j$.util.stream;

/* loaded from: classes2.dex */
public final class n5 extends e5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12736b;

    /* renamed from: c, reason: collision with root package name */
    public long f12737c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f12738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(o5 o5Var, k5 k5Var) {
        super(k5Var);
        this.f12738d = o5Var;
        this.f12736b = o5Var.f12748s;
        long j6 = o5Var.f12749t;
        this.f12737c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12607a.c(u3.X(j6, this.f12738d.f12748s, this.f12737c));
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        long j6 = this.f12736b;
        if (j6 == 0) {
            long j7 = this.f12737c;
            if (j7 > 0) {
                this.f12737c = j7 - 1;
                this.f12607a.accept(i6);
                return;
            }
            return;
        }
        this.f12736b = j6 - 1;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final boolean e() {
        return this.f12737c == 0 || this.f12607a.e();
    }
}
