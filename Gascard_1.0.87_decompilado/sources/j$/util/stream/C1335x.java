package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;

/* renamed from: j$.util.stream.x, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1335x extends AbstractC1333w2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11325b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231c f11326c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1335x(AbstractC1231c abstractC1231c, D2 d22, int i6) {
        super(d22);
        this.f11325b = i6;
        this.f11326c = abstractC1231c;
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public void f(long j) {
        switch (this.f11325b) {
            case 4:
                this.f11312a.f(-1L);
                return;
            default:
                super.f(j);
                return;
        }
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        switch (this.f11325b) {
            case 0:
                this.f11312a.accept((D2) ((DoubleFunction) ((C1340y) this.f11326c).f11335t).apply(d6));
                return;
            case 1:
                this.f11312a.accept(((DoubleUnaryOperator) ((C1345z) this.f11326c).f11341t).applyAsDouble(d6));
                return;
            case 2:
                this.f11312a.accept(((DoubleToIntFunction) ((A) this.f11326c).f10903t).applyAsInt(d6));
                return;
            case 3:
                this.f11312a.accept(((DoubleToLongFunction) ((B) this.f11326c).f10907t).applyAsLong(d6));
                return;
            case 4:
                if (((DoublePredicate) ((C1345z) this.f11326c).f11341t).test(d6)) {
                    this.f11312a.accept(d6);
                    return;
                }
                return;
            default:
                ((DoubleConsumer) ((C1345z) this.f11326c).f11341t).accept(d6);
                this.f11312a.accept(d6);
                return;
        }
    }
}
