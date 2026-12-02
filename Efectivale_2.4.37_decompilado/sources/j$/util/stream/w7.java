package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class w7 extends y7 implements j$.util.z0, IntConsumer {

    /* renamed from: f, reason: collision with root package name */
    public int f12873f;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.b(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.i(this, consumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.b8, j$.util.i1] */
    @Override // j$.util.stream.b8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        return new b8((j$.util.z0) i1Var, this);
    }

    @Override // j$.util.stream.y7
    public final void g(Object obj) {
        ((IntConsumer) obj).accept(this.f12873f);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f12873f = i6;
    }

    @Override // j$.util.stream.y7
    public final f7 j(int i6) {
        return new d7(i6);
    }
}
