package j$.util.stream;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class e4 extends q4 implements p4 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12604b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BiFunction f12605c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f12606d;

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
        this.f12776a = this.f12606d.apply(this.f12776a, ((e4) p4Var).f12776a);
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12776a = this.f12604b;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12776a = this.f12605c.apply(this.f12776a, obj);
    }

    public e4(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        this.f12604b = obj;
        this.f12605c = biFunction;
        this.f12606d = binaryOperator;
    }
}
