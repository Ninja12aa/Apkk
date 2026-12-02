package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class f5 implements j5 {

    /* renamed from: a, reason: collision with root package name */
    public final k5 f12622a;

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

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
    }

    public f5(k5 k5Var) {
        this.f12622a = (k5) Objects.requireNonNull(k5Var);
    }

    @Override // j$.util.stream.k5
    public void c(long j6) {
        this.f12622a.c(j6);
    }

    @Override // j$.util.stream.k5
    public void end() {
        this.f12622a.end();
    }

    @Override // j$.util.stream.k5
    public boolean e() {
        return this.f12622a.e();
    }
}
