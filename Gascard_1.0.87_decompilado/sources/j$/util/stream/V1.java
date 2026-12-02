package j$.util.stream;

import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class V1 extends AbstractC1269j2 implements InterfaceC1264i2, A2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f11056b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjDoubleConsumer f11057c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1330w f11058d;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        C1330w c1330w = this.f11058d;
        Object obj = this.f11203a;
        c1330w.f11311b.accept(obj, ((V1) interfaceC1264i2).f11203a);
        this.f11203a = obj;
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11203a = this.f11056b.get();
    }

    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f11057c.accept(this.f11203a, d6);
    }

    public V1(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, C1330w c1330w) {
        this.f11056b = supplier;
        this.f11057c = objDoubleConsumer;
        this.f11058d = c1330w;
    }
}
