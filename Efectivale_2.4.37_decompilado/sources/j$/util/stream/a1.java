package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;

/* loaded from: classes2.dex */
public final class a1 extends f5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12542b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f12543c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1(a aVar, k5 k5Var, int i6) {
        super(k5Var);
        this.f12542b = i6;
        this.f12543c = aVar;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public void c(long j6) {
        switch (this.f12542b) {
            case 4:
                this.f12622a.c(-1L);
                return;
            default:
                super.c(j6);
                return;
        }
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        switch (this.f12542b) {
            case 0:
                this.f12622a.accept((k5) ((LongFunction) ((p) this.f12543c).f12756t).apply(j6));
                return;
            case 1:
                ((s) this.f12543c).getClass();
                LongUnaryOperator longUnaryOperator = null;
                longUnaryOperator.applyAsLong(j6);
                throw null;
            case 2:
                ((r) this.f12543c).getClass();
                LongToIntFunction longToIntFunction = null;
                longToIntFunction.applyAsInt(j6);
                throw null;
            case 3:
                ((q) this.f12543c).getClass();
                LongToDoubleFunction longToDoubleFunction = null;
                longToDoubleFunction.applyAsDouble(j6);
                throw null;
            case 4:
                ((s) this.f12543c).getClass();
                LongPredicate longPredicate = null;
                longPredicate.test(j6);
                throw null;
            default:
                ((LongConsumer) ((d1) this.f12543c).f12599t).accept(j6);
                this.f12622a.accept(j6);
                return;
        }
    }
}
