package j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

/* loaded from: classes2.dex */
public final class s0 extends e5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12794b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f12795c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(a aVar, k5 k5Var, int i6) {
        super(k5Var);
        this.f12794b = i6;
        this.f12795c = aVar;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public void c(long j6) {
        switch (this.f12794b) {
            case 5:
                this.f12607a.c(-1L);
                return;
            default:
                super.c(j6);
                return;
        }
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        switch (this.f12794b) {
            case 0:
                this.f12607a.accept((k5) ((IntFunction) ((p) this.f12795c).f12753t).apply(i6));
                return;
            case 1:
                ((IntConsumer) ((t0) this.f12795c).f12814t).accept(i6);
                this.f12607a.accept(i6);
                return;
            case 2:
                ((r) this.f12795c).getClass();
                IntUnaryOperator intUnaryOperator = null;
                intUnaryOperator.applyAsInt(i6);
                throw null;
            case 3:
                ((s) this.f12795c).getClass();
                IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i6);
                throw null;
            case 4:
                ((q) this.f12795c).getClass();
                IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i6);
                throw null;
            default:
                ((r) this.f12795c).getClass();
                IntPredicate intPredicate = null;
                intPredicate.test(i6);
                throw null;
        }
    }
}
