package j$.util.stream;

/* loaded from: classes2.dex */
public final class n5 extends e5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12739b;

    /* renamed from: c, reason: collision with root package name */
    public long f12740c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f12741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(o5 o5Var, k5 k5Var) {
        super(k5Var);
        this.f12741d = o5Var;
        this.f12739b = o5Var.f12751s;
        long j6 = o5Var.f12752t;
        this.f12740c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12610a.c(u3.X(j6, this.f12741d.f12751s, this.f12740c));
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        long j6 = this.f12739b;
        if (j6 == 0) {
            long j7 = this.f12740c;
            if (j7 > 0) {
                this.f12740c = j7 - 1;
                this.f12610a.accept(i6);
                return;
            }
            return;
        }
        this.f12739b = j6 - 1;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final boolean e() {
        return this.f12740c == 0 || this.f12610a.e();
    }
}
