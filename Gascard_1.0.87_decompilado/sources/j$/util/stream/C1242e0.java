package j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

/* renamed from: j$.util.stream.e0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1242e0 extends AbstractC1338x2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11148b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231c f11149c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1242e0(AbstractC1231c abstractC1231c, D2 d22, int i6) {
        super(d22);
        this.f11148b = i6;
        this.f11149c = abstractC1231c;
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public void f(long j) {
        switch (this.f11148b) {
            case 5:
                this.f11327a.f(-1L);
                return;
            default:
                super.f(j);
                return;
        }
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        switch (this.f11148b) {
            case 0:
                this.f11327a.accept((D2) ((IntFunction) ((C1340y) this.f11149c).f11335t).apply(i6));
                return;
            case 1:
                ((IntConsumer) ((A) this.f11149c).f10903t).accept(i6);
                this.f11327a.accept(i6);
                return;
            case 2:
                this.f11327a.accept(((IntUnaryOperator) ((A) this.f11149c).f10903t).applyAsInt(i6));
                return;
            case 3:
                this.f11327a.accept(((IntToLongFunction) ((B) this.f11149c).f10907t).applyAsLong(i6));
                return;
            case 4:
                this.f11327a.accept(((IntToDoubleFunction) ((C1345z) this.f11149c).f11341t).applyAsDouble(i6));
                return;
            default:
                if (((IntPredicate) ((A) this.f11149c).f10903t).test(i6)) {
                    this.f11327a.accept(i6);
                    return;
                }
                return;
        }
    }
}
