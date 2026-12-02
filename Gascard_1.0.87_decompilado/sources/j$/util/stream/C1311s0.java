package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;

/* renamed from: j$.util.stream.s0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1311s0 extends AbstractC1343y2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11262b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231c f11263c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1311s0(AbstractC1231c abstractC1231c, D2 d22, int i6) {
        super(d22);
        this.f11262b = i6;
        this.f11263c = abstractC1231c;
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public void f(long j) {
        switch (this.f11262b) {
            case 4:
                this.f11336a.f(-1L);
                return;
            default:
                super.f(j);
                return;
        }
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        switch (this.f11262b) {
            case 0:
                this.f11336a.accept((D2) ((LongFunction) ((C1340y) this.f11263c).f11335t).apply(j));
                return;
            case 1:
                this.f11336a.accept(((LongUnaryOperator) ((B) this.f11263c).f10907t).applyAsLong(j));
                return;
            case 2:
                this.f11336a.accept(((LongToIntFunction) ((A) this.f11263c).f10903t).applyAsInt(j));
                return;
            case 3:
                this.f11336a.accept(((LongToDoubleFunction) ((C1345z) this.f11263c).f11341t).applyAsDouble(j));
                return;
            case 4:
                if (((LongPredicate) ((B) this.f11263c).f10907t).test(j)) {
                    this.f11336a.accept(j);
                    return;
                }
                return;
            default:
                ((LongConsumer) ((B) this.f11263c).f10907t).accept(j);
                this.f11336a.accept(j);
                return;
        }
    }
}
