package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class m4 extends q4 implements p4, i5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Supplier f12722b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjIntConsumer f12723c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f12724d;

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
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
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

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12776a = this.f12724d.apply(this.f12776a, ((m4) p4Var).f12776a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12776a = this.f12722b.get();
    }

    @Override // j$.util.stream.k5
    public final void accept(int i6) {
        this.f12723c.accept(this.f12776a, i6);
    }

    public m4(Supplier supplier, ObjIntConsumer objIntConsumer, n nVar) {
        this.f12722b = supplier;
        this.f12723c = objIntConsumer;
        this.f12724d = nVar;
    }
}
