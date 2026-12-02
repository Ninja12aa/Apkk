package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;

/* renamed from: j$.util.stream.p2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1299p2 extends AbstractC1246f {

    /* renamed from: h, reason: collision with root package name */
    public final N1 f11247h;

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC1246f abstractC1246f = this.f11163d;
        if (abstractC1246f != null) {
            InterfaceC1264i2 interfaceC1264i2 = (InterfaceC1264i2) ((C1299p2) abstractC1246f).f11165f;
            interfaceC1264i2.l((InterfaceC1264i2) ((C1299p2) this.f11164e).f11165f);
            this.f11165f = interfaceC1264i2;
        }
        super.onCompletion(countedCompleter);
    }

    public C1299p2(N1 n12, N1 n13, Spliterator spliterator) {
        super(n13, spliterator);
        this.f11247h = n12;
    }

    public C1299p2(C1299p2 c1299p2, Spliterator spliterator) {
        super(c1299p2, spliterator);
        this.f11247h = c1299p2.f11247h;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new C1299p2(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        N1 n12 = this.f11160a;
        InterfaceC1264i2 L3 = this.f11247h.L();
        n12.M(this.f11161b, L3);
        return L3;
    }
}
