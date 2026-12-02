package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class q6 extends s6 implements j$.util.c1 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r6 f12782g;

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.c(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.j(this, consumer);
    }

    @Override // j$.util.stream.s6
    public final void a(int i6, Object obj, Object obj2) {
        ((LongConsumer) obj2).accept(((long[]) obj)[i6]);
    }

    @Override // j$.util.stream.s6
    public final j$.util.f1 b(Object obj, int i6, int i7) {
        long[] jArr = (long[]) obj;
        int i8 = i7 + i6;
        j$.util.w1.a(((long[]) Objects.requireNonNull(jArr)).length, i6, i8);
        return new j$.util.v1(jArr, i6, i8, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(r6 r6Var, int i6, int i7, int i8, int i9) {
        super(r6Var, i6, i7, i8, i9);
        this.f12782g = r6Var;
    }

    @Override // j$.util.stream.s6
    public final j$.util.f1 c(int i6, int i7, int i8, int i9) {
        return new q6(this.f12782g, i6, i7, i8, i9);
    }
}
