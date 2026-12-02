package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class S3 extends U3 implements j$.util.y, IntConsumer {

    /* renamed from: f, reason: collision with root package name */
    public int f11044f;

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.Spliterator, j$.util.stream.X3] */
    @Override // j$.util.stream.X3
    public final Spliterator b(Spliterator spliterator) {
        return new X3((j$.util.y) spliterator, this);
    }

    @Override // j$.util.stream.U3
    public final void d(Object obj) {
        ((IntConsumer) obj).accept(this.f11044f);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f11044f = i6;
    }

    @Override // j$.util.stream.U3
    public final A3 e(int i6) {
        return new C1344y3(i6);
    }
}
