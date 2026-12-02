package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public abstract class d5 implements h5 {

    /* renamed from: a, reason: collision with root package name */
    public final k5 f12602a;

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

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
    }

    public d5(k5 k5Var) {
        this.f12602a = (k5) Objects.requireNonNull(k5Var);
    }

    @Override // j$.util.stream.k5
    public void c(long j6) {
        this.f12602a.c(j6);
    }

    @Override // j$.util.stream.k5
    public void end() {
        this.f12602a.end();
    }

    @Override // j$.util.stream.k5
    public boolean e() {
        return this.f12602a.e();
    }
}
