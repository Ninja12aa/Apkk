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
    public final /* synthetic */ int f12797b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f12798c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(a aVar, k5 k5Var, int i6) {
        super(k5Var);
        this.f12797b = i6;
        this.f12798c = aVar;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public void c(long j6) {
        switch (this.f12797b) {
            case 5:
                this.f12610a.c(-1L);
                return;
            default:
                super.c(j6);
                return;
        }
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        switch (this.f12797b) {
            case 0:
                this.f12610a.accept((k5) ((IntFunction) ((p) this.f12798c).f12756t).apply(i6));
                return;
            case 1:
                ((IntConsumer) ((t0) this.f12798c).f12817t).accept(i6);
                this.f12610a.accept(i6);
                return;
            case 2:
                ((r) this.f12798c).getClass();
                IntUnaryOperator intUnaryOperator = null;
                intUnaryOperator.applyAsInt(i6);
                throw null;
            case 3:
                ((s) this.f12798c).getClass();
                IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i6);
                throw null;
            case 4:
                ((q) this.f12798c).getClass();
                IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i6);
                throw null;
            default:
                ((r) this.f12798c).getClass();
                IntPredicate intPredicate = null;
                intPredicate.test(i6);
                throw null;
        }
    }
}
