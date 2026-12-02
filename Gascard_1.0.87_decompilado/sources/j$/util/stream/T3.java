package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class T3 extends U3 implements j$.util.B, LongConsumer {

    /* renamed from: f, reason: collision with root package name */
    public long f11051f;

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.Spliterator, j$.util.stream.X3] */
    @Override // j$.util.stream.X3
    public final Spliterator b(Spliterator spliterator) {
        return new X3((j$.util.B) spliterator, this);
    }

    @Override // j$.util.stream.U3
    public final void d(Object obj) {
        ((LongConsumer) obj).accept(this.f11051f);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.f11051f = j;
    }

    @Override // j$.util.stream.U3
    public final A3 e(int i6) {
        return new C1349z3(i6);
    }
}
