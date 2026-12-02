package j$.util.stream;

/* loaded from: classes2.dex */
public final class g4 extends AbstractC1338x2 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f11186b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h4 f11187c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(h4 h4Var, D2 d22) {
        super(d22);
        this.f11187c = h4Var;
        this.f11186b = true;
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final void f(long j) {
        this.f11327a.f(-1L);
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        if (this.f11186b) {
            boolean test = this.f11187c.f11196t.test(i6);
            this.f11186b = test;
            if (test) {
                this.f11327a.accept(i6);
            }
        }
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final boolean h() {
        return !this.f11186b || this.f11327a.h();
    }
}
