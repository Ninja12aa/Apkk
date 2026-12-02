package j$.util.stream;

/* loaded from: classes2.dex */
public final class f4 extends AbstractC1348z2 implements q4 {

    /* renamed from: b, reason: collision with root package name */
    public long f11176b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11177c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f11179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(e4 e4Var, D2 d22, boolean z3) {
        super(d22);
        this.f11179e = e4Var;
        this.f11178d = z3;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z3;
        boolean z4;
        if (!this.f11177c) {
            boolean test = this.f11179e.f11158t.test(obj);
            this.f11177c = !test;
            if (test) {
                z3 = false;
                z4 = this.f11178d;
                if (z4 && !z3) {
                    this.f11176b++;
                }
                if (!z4 || z3) {
                    this.f11343a.accept((D2) obj);
                }
                return;
            }
        }
        z3 = true;
        z4 = this.f11178d;
        if (z4) {
            this.f11176b++;
        }
        if (z4) {
        }
        this.f11343a.accept((D2) obj);
    }

    @Override // j$.util.stream.q4
    public final long k() {
        return this.f11176b;
    }
}
