package j$.util.stream;

import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.f2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1249f2 extends AbstractC1269j2 implements InterfaceC1264i2, B2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f11167b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjIntConsumer f11168c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1330w f11169d;

    @Override // j$.util.stream.InterfaceC1264i2
    public final void l(InterfaceC1264i2 interfaceC1264i2) {
        C1330w c1330w = this.f11169d;
        Object obj = this.f11203a;
        c1330w.f11311b.accept(obj, ((C1249f2) interfaceC1264i2).f11203a);
        this.f11203a = obj;
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        this.f11203a = this.f11167b.get();
    }

    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f11168c.accept(this.f11203a, i6);
    }

    public C1249f2(Supplier supplier, ObjIntConsumer objIntConsumer, C1330w c1330w) {
        this.f11167b = supplier;
        this.f11168c = objIntConsumer;
        this.f11169d = c1330w;
    }
}
