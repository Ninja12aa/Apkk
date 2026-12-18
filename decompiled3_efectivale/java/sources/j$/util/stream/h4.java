package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class h4 extends q4 implements p4 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f12639b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f12640c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f12641d;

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

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12776a = this.f12641d.apply(this.f12776a, ((h4) p4Var).f12776a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12776a = this.f12639b.get();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12640c.accept(this.f12776a, obj);
    }

    public h4(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator) {
        this.f12639b = supplier;
        this.f12640c = biConsumer;
        this.f12641d = binaryOperator;
    }
}
