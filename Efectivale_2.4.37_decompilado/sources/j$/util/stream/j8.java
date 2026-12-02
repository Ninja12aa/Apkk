package j$.util.stream;

/* loaded from: classes2.dex */
public final class j8 extends g5 implements r8 {

    /* renamed from: b, reason: collision with root package name */
    public long f12685b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12686c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f12687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f12688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(i8 i8Var, k5 k5Var, boolean z6) {
        super(k5Var);
        this.f12688e = i8Var;
        this.f12687d = z6;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z6;
        boolean z7;
        if (!this.f12686c) {
            boolean test = this.f12688e.f12670t.test(obj);
            this.f12686c = !test;
            if (test) {
                z6 = false;
                z7 = this.f12687d;
                if (z7 && !z6) {
                    this.f12685b++;
                }
                if (!z7 || z6) {
                    this.f12633a.accept((k5) obj);
                }
                return;
            }
        }
        z6 = true;
        z7 = this.f12687d;
        if (z7) {
            this.f12685b++;
        }
        if (z7) {
        }
        this.f12633a.accept((k5) obj);
    }

    @Override // j$.util.stream.r8
    public final long h() {
        return this.f12685b;
    }
}
