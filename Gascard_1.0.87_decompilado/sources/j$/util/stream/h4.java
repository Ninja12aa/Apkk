package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;

/* loaded from: classes2.dex */
public final class h4 extends AbstractC1272k0 implements p4 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11195s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ IntPredicate f11196t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h4(AbstractC1282m0 abstractC1282m0, int i6, IntPredicate intPredicate, int i7) {
        super(abstractC1282m0, i6);
        this.f11195s = i7;
        this.f11196t = intPredicate;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator V(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        switch (this.f11195s) {
            case 0:
                if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
                    return U(abstractC1231c, spliterator, new C1226b(11)).spliterator();
                }
                return new u4((j$.util.y) abstractC1231c.O(spliterator), false, this.f11196t, 1);
            default:
                if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
                    return U(abstractC1231c, spliterator, new C1226b(12)).spliterator();
                }
                return new u4((j$.util.y) abstractC1231c.O(spliterator), false, this.f11196t, 0);
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        switch (this.f11195s) {
            case 0:
                return (W0) new s4(this, n12, spliterator, intFunction).invoke();
            default:
                return (W0) new r4(this, n12, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11195s) {
            case 0:
                return new g4(this, d22);
            default:
                return new i4(this, d22, false);
        }
    }

    @Override // j$.util.stream.p4
    public q4 c(O0 o02, boolean z3) {
        return new i4(this, o02, z3);
    }
}
