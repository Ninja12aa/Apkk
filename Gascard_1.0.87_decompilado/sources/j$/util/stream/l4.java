package j$.util.stream;

/* loaded from: classes2.dex */
public final class l4 extends AbstractC1343y2 implements q4 {

    /* renamed from: b, reason: collision with root package name */
    public long f11213b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11214c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f11216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(k4 k4Var, D2 d22, boolean z3) {
        super(d22);
        this.f11216e = k4Var;
        this.f11215d = z3;
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        boolean z3;
        boolean z4;
        if (!this.f11214c) {
            boolean test = this.f11216e.f11211t.test(j);
            this.f11214c = !test;
            if (test) {
                z3 = false;
                z4 = this.f11215d;
                if (z4 && !z3) {
                    this.f11213b++;
                }
                if (!z4 || z3) {
                    this.f11336a.accept(j);
                }
                return;
            }
        }
        z3 = true;
        z4 = this.f11215d;
        if (z4) {
            this.f11213b++;
        }
        if (z4) {
        }
        this.f11336a.accept(j);
    }

    @Override // j$.util.stream.q4
    public final long k() {
        return this.f11213b;
    }
}
