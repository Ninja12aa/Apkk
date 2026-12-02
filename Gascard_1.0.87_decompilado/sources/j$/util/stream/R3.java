package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class R3 extends U3 implements InterfaceC1352v, DoubleConsumer {

    /* renamed from: f, reason: collision with root package name */
    public double f11037f;

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.Spliterator, j$.util.stream.X3] */
    @Override // j$.util.stream.X3
    public final Spliterator b(Spliterator spliterator) {
        return new X3((InterfaceC1352v) spliterator, this);
    }

    @Override // j$.util.stream.U3
    public final void d(Object obj) {
        ((DoubleConsumer) obj).accept(this.f11037f);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f11037f = d6;
    }

    @Override // j$.util.stream.U3
    public final A3 e(int i6) {
        return new C1339x3(i6);
    }
}
