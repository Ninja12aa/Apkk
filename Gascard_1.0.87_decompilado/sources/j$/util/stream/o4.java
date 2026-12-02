package j$.util.stream;

/* loaded from: classes2.dex */
public final class o4 extends AbstractC1333w2 implements q4 {

    /* renamed from: b, reason: collision with root package name */
    public long f11239b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11240c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n4 f11242e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(n4 n4Var, D2 d22, boolean z3) {
        super(d22);
        this.f11242e = n4Var;
        this.f11241d = z3;
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        boolean z3;
        boolean z4;
        if (!this.f11240c) {
            boolean test = this.f11242e.f11233t.test(d6);
            this.f11240c = !test;
            if (test) {
                z3 = false;
                z4 = this.f11241d;
                if (z4 && !z3) {
                    this.f11239b++;
                }
                if (!z4 || z3) {
                    this.f11312a.accept(d6);
                }
                return;
            }
        }
        z3 = true;
        z4 = this.f11241d;
        if (z4) {
            this.f11239b++;
        }
        if (z4) {
        }
        this.f11312a.accept(d6);
    }

    @Override // j$.util.stream.q4
    public final long k() {
        return this.f11239b;
    }
}
