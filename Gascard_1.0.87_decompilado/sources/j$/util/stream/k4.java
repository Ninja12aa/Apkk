package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.LongPredicate;

/* loaded from: classes2.dex */
public final class k4 extends AbstractC1331w0 implements p4 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11210s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ LongPredicate f11211t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k4(AbstractC1341y0 abstractC1341y0, int i6, LongPredicate longPredicate, int i7) {
        super(abstractC1341y0, i6);
        this.f11210s = i7;
        this.f11211t = longPredicate;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator V(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        switch (this.f11210s) {
            case 0:
                if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
                    return U(abstractC1231c, spliterator, new C1226b(13)).spliterator();
                }
                return new v4((j$.util.B) abstractC1231c.O(spliterator), this.f11211t, 1);
            default:
                if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
                    return U(abstractC1231c, spliterator, new C1226b(14)).spliterator();
                }
                return new v4((j$.util.B) abstractC1231c.O(spliterator), this.f11211t, 0);
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        switch (this.f11210s) {
            case 0:
                return (W0) new s4(this, n12, spliterator, intFunction).invoke();
            default:
                return (W0) new r4(this, n12, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11210s) {
            case 0:
                return new j4(this, d22);
            default:
                return new l4(this, d22, false);
        }
    }

    @Override // j$.util.stream.p4
    public q4 c(O0 o02, boolean z3) {
        return new l4(this, o02, z3);
    }
}
