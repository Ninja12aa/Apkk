package j$.util.stream;

import java.util.function.IntBinaryOperator;

/* renamed from: j$.util.stream.c2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1234c2 implements InterfaceC1264i2, B2 {

    /* renamed from: a, reason: collision with root package name */
    public int f11130a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11131b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IntBinaryOperator f11132c;

    public C1234c2(int i6, IntBinaryOperator intBinaryOperator) {
        this.f11131b = i6;
        this.f11132c = intBinaryOperator;
    }

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        accept(((C1234c2) interfaceC1264i2).f11130a);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11130a = this.f11131b;
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f11130a = this.f11132c.applyAsInt(this.f11130a, i6);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Integer.valueOf(this.f11130a);
    }
}
