package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class x7 extends y7 implements j$.util.c1, LongConsumer {

    /* renamed from: f, reason: collision with root package name */
    public long f12884f;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.c(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.j(this, consumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.b8, j$.util.i1] */
    @Override // j$.util.stream.b8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        return new b8((j$.util.c1) i1Var, this);
    }

    @Override // j$.util.stream.y7
    public final void g(Object obj) {
        ((LongConsumer) obj).accept(this.f12884f);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12884f = j6;
    }

    @Override // j$.util.stream.y7
    public final f7 j(int i6) {
        return new e7(i6);
    }
}
