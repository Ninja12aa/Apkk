package j$.util.stream;

/* loaded from: classes2.dex */
public final class i4 extends AbstractC1338x2 implements q4 {

    /* renamed from: b, reason: collision with root package name */
    public long f11198b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11199c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f11201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(h4 h4Var, D2 d22, boolean z3) {
        super(d22);
        this.f11201e = h4Var;
        this.f11200d = z3;
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        boolean z3;
        boolean z4;
        if (!this.f11199c) {
            boolean test = this.f11201e.f11196t.test(i6);
            this.f11199c = !test;
            if (test) {
                z3 = false;
                z4 = this.f11200d;
                if (z4 && !z3) {
                    this.f11198b++;
                }
                if (!z4 || z3) {
                    this.f11327a.accept(i6);
                }
                return;
            }
        }
        z3 = true;
        z4 = this.f11200d;
        if (z4) {
            this.f11198b++;
        }
        if (z4) {
        }
        this.f11327a.accept(i6);
    }

    @Override // j$.util.stream.q4
    public final long k() {
        return this.f11198b;
    }
}
