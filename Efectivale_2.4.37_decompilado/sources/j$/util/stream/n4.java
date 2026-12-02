package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class n4 implements p4, j5 {

    /* renamed from: a, reason: collision with root package name */
    public long f12736a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12737b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f12738c;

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
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
    }

    public n4(long j6, LongBinaryOperator longBinaryOperator) {
        this.f12737b = j6;
        this.f12738c = longBinaryOperator;
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        accept(((n4) p4Var).f12736a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12736a = this.f12737b;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12736a = this.f12738c.applyAsLong(this.f12736a, j6);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f12736a);
    }
}
