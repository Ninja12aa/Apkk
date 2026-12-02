package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;

/* loaded from: classes2.dex */
public final class o extends d5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12744b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f12745c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(a aVar, k5 k5Var, int i6) {
        super(k5Var);
        this.f12744b = i6;
        this.f12745c = aVar;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public void c(long j6) {
        switch (this.f12744b) {
            case 4:
                this.f12602a.c(-1L);
                return;
            default:
                super.c(j6);
                return;
        }
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        switch (this.f12744b) {
            case 0:
                this.f12602a.accept((k5) ((DoubleFunction) ((p) this.f12745c).f12756t).apply(d6));
                return;
            case 1:
                ((q) this.f12745c).getClass();
                DoubleUnaryOperator doubleUnaryOperator = null;
                doubleUnaryOperator.applyAsDouble(d6);
                throw null;
            case 2:
                ((r) this.f12745c).getClass();
                DoubleToIntFunction doubleToIntFunction = null;
                doubleToIntFunction.applyAsInt(d6);
                throw null;
            case 3:
                ((s) this.f12745c).getClass();
                DoubleToLongFunction doubleToLongFunction = null;
                doubleToLongFunction.applyAsLong(d6);
                throw null;
            case 4:
                ((q) this.f12745c).getClass();
                DoublePredicate doublePredicate = null;
                doublePredicate.test(d6);
                throw null;
            default:
                ((DoubleConsumer) ((u) this.f12745c).f12832t).accept(d6);
                this.f12602a.accept(d6);
                return;
        }
    }
}
