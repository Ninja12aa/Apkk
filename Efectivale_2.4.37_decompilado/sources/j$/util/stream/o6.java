package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class o6 extends s6 implements j$.util.z0 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p6 f12753g;

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.b(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.i(this, consumer);
    }

    @Override // j$.util.stream.s6
    public final void a(int i6, Object obj, Object obj2) {
        ((IntConsumer) obj2).accept(((int[]) obj)[i6]);
    }

    @Override // j$.util.stream.s6
    public final j$.util.f1 b(Object obj, int i6, int i7) {
        int[] iArr = (int[]) obj;
        int i8 = i7 + i6;
        j$.util.w1.a(((int[]) Objects.requireNonNull(iArr)).length, i6, i8);
        return new j$.util.t1(iArr, i6, i8, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(p6 p6Var, int i6, int i7, int i8, int i9) {
        super(p6Var, i6, i7, i8, i9);
        this.f12753g = p6Var;
    }

    @Override // j$.util.stream.s6
    public final j$.util.f1 c(int i6, int i7, int i8, int i9) {
        return new o6(this.f12753g, i6, i7, i8, i9);
    }
}
