package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class m6 extends s6 implements j$.util.w0 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n6 f12730g;

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.h(this, consumer);
    }

    @Override // j$.util.stream.s6
    public final void a(int i6, Object obj, Object obj2) {
        ((DoubleConsumer) obj2).accept(((double[]) obj)[i6]);
    }

    @Override // j$.util.stream.s6
    public final j$.util.f1 b(Object obj, int i6, int i7) {
        double[] dArr = (double[]) obj;
        int i8 = i7 + i6;
        j$.util.w1.a(((double[]) Objects.requireNonNull(dArr)).length, i6, i8);
        return new j$.util.o1(dArr, i6, i8, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(n6 n6Var, int i6, int i7, int i8, int i9) {
        super(n6Var, i6, i7, i8, i9);
        this.f12730g = n6Var;
    }

    @Override // j$.util.stream.s6
    public final j$.util.f1 c(int i6, int i7, int i8, int i9) {
        return new m6(this.f12730g, i6, i7, i8, i9);
    }
}
