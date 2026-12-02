package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class g5 implements k5 {

    /* renamed from: a, reason: collision with root package name */
    public final k5 f12633a;

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public g5(k5 k5Var) {
        this.f12633a = (k5) Objects.requireNonNull(k5Var);
    }

    @Override // j$.util.stream.k5
    public void c(long j6) {
        this.f12633a.c(j6);
    }

    @Override // j$.util.stream.k5
    public void end() {
        this.f12633a.end();
    }

    @Override // j$.util.stream.k5
    public boolean e() {
        return this.f12633a.e();
    }
}
