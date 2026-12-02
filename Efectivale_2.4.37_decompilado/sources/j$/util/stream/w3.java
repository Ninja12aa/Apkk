package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class w3 extends q4 implements p4, j5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f12867b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjLongConsumer f12868c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f12869d;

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

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12779a = this.f12869d.apply(this.f12779a, ((w3) p4Var).f12779a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12779a = this.f12867b.get();
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12868c.accept(this.f12779a, j6);
    }

    public w3(Supplier supplier, ObjLongConsumer objLongConsumer, n nVar) {
        this.f12867b = supplier;
        this.f12868c = objLongConsumer;
        this.f12869d = nVar;
    }
}
