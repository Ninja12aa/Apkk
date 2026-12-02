package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.a2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1224a2 extends AbstractC1269j2 implements InterfaceC1264i2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f11106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f11107c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f11108d;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        this.f11203a = this.f11108d.apply(this.f11203a, ((C1224a2) interfaceC1264i2).f11203a);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11203a = this.f11106b.get();
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11107c.accept(this.f11203a, obj);
    }

    public C1224a2(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator) {
        this.f11106b = supplier;
        this.f11107c = biConsumer;
        this.f11108d = binaryOperator;
    }
}
