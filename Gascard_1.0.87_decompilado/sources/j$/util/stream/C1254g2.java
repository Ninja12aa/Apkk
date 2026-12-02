package j$.util.stream;

import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.g2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1254g2 implements InterfaceC1264i2, C2 {

    /* renamed from: a, reason: collision with root package name */
    public long f11182a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11183b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f11184c;

    public C1254g2(long j, LongBinaryOperator longBinaryOperator) {
        this.f11183b = j;
        this.f11184c = longBinaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        accept(((C1254g2) interfaceC1264i2).f11182a);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11182a = this.f11183b;
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        this.f11182a = this.f11184c.applyAsLong(this.f11182a, j);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f11182a);
    }
}
