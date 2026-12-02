package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class o4 implements p4, j5 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12748a;

    /* renamed from: b, reason: collision with root package name */
    public long f12749b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LongBinaryOperator f12750c;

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

    public o4(LongBinaryOperator longBinaryOperator) {
        this.f12750c = longBinaryOperator;
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        o4 o4Var = (o4) p4Var;
        if (o4Var.f12748a) {
            return;
        }
        accept(o4Var.f12749b);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12748a = true;
        this.f12749b = 0L;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        if (this.f12748a) {
            this.f12748a = false;
            this.f12749b = j6;
        } else {
            this.f12749b = this.f12750c.applyAsLong(this.f12749b, j6);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f12748a ? j$.util.f0.f12460c : new j$.util.f0(this.f12749b);
    }
}
