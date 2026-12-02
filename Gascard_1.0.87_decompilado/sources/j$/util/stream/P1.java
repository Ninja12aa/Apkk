package j$.util.stream;

import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class P1 extends AbstractC1269j2 implements InterfaceC1264i2, C2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f11017b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjLongConsumer f11018c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1330w f11019d;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        C1330w c1330w = this.f11019d;
        Object obj = this.f11203a;
        c1330w.f11311b.accept(obj, ((P1) interfaceC1264i2).f11203a);
        this.f11203a = obj;
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11203a = this.f11017b.get();
    }

    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        this.f11018c.accept(this.f11203a, j);
    }

    public P1(Supplier supplier, ObjLongConsumer objLongConsumer, C1330w c1330w) {
        this.f11017b = supplier;
        this.f11018c = objLongConsumer;
        this.f11019d = c1330w;
    }
}
