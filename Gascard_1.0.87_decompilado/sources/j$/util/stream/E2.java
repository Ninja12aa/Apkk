package j$.util.stream;

/* loaded from: classes2.dex */
public final class E2 extends AbstractC1348z2 {

    /* renamed from: b, reason: collision with root package name */
    public long f10932b;

    /* renamed from: c, reason: collision with root package name */
    public long f10933c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F2 f10934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(F2 f2, D2 d22) {
        super(d22);
        this.f10934d = f2;
        this.f10932b = f2.f10940s;
        long j = f2.f10941t;
        this.f10933c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void f(long j) {
        this.f11343a.f(N1.f(j, this.f10934d.f10940s, this.f10933c));
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        long j = this.f10932b;
        if (j == 0) {
            long j6 = this.f10933c;
            if (j6 > 0) {
                this.f10933c = j6 - 1;
                this.f11343a.accept((D2) obj);
                return;
            }
            return;
        }
        this.f10932b = j - 1;
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final boolean h() {
        return this.f10933c == 0 || this.f11343a.h();
    }
}
