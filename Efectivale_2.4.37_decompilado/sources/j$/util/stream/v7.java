package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class v7 extends y7 implements j$.util.w0, DoubleConsumer {

    /* renamed from: f, reason: collision with root package name */
    public double f12864f;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.h(this, consumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.b8, j$.util.i1] */
    @Override // j$.util.stream.b8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        return new b8((j$.util.w0) i1Var, this);
    }

    @Override // j$.util.stream.y7
    public final void g(Object obj) {
        ((DoubleConsumer) obj).accept(this.f12864f);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12864f = d6;
    }

    @Override // j$.util.stream.y7
    public final f7 j(int i6) {
        return new c7(i6);
    }
}
