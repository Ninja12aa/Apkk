package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.b2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1229b2 extends AbstractC1269j2 implements InterfaceC1264i2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f11114b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f11115c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f11116d;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        this.f11116d.accept(this.f11203a, ((C1229b2) interfaceC1264i2).f11203a);
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11203a = this.f11114b.get();
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11115c.accept(this.f11203a, obj);
    }

    public C1229b2(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        this.f11114b = supplier;
        this.f11115c = biConsumer;
        this.f11116d = biConsumer2;
    }
}
