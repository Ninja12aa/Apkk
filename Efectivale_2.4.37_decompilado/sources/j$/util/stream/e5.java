package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public abstract class e5 implements i5 {

    /* renamed from: a, reason: collision with root package name */
    public final k5 f12610a;

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        u3.G(this, num);
    }

    public e5(k5 k5Var) {
        this.f12610a = (k5) Objects.requireNonNull(k5Var);
    }

    @Override // j$.util.stream.k5
    public void c(long j6) {
        this.f12610a.c(j6);
    }

    @Override // j$.util.stream.k5
    public void end() {
        this.f12610a.end();
    }

    @Override // j$.util.stream.k5
    public boolean e() {
        return this.f12610a.e();
    }
}
