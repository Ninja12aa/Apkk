package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.function.DoublePredicate;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class n4 extends F implements p4 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11232s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ DoublePredicate f11233t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4(H h6, int i6, DoublePredicate doublePredicate, int i7) {
        super(h6, i6);
        this.f11232s = i7;
        this.f11233t = doublePredicate;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator V(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        switch (this.f11232s) {
            case 0:
                if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
                    return U(abstractC1231c, spliterator, new C1226b(15)).spliterator();
                }
                return new t4((InterfaceC1352v) abstractC1231c.O(spliterator), this.f11233t, 1);
            default:
                if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
                    return U(abstractC1231c, spliterator, new C1226b(16)).spliterator();
                }
                return new t4((InterfaceC1352v) abstractC1231c.O(spliterator), this.f11233t, 0);
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        switch (this.f11232s) {
            case 0:
                return (W0) new s4(this, n12, spliterator, intFunction).invoke();
            default:
                return (W0) new r4(this, n12, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11232s) {
            case 0:
                return new m4(this, d22);
            default:
                return new o4(this, d22, false);
        }
    }

    @Override // j$.util.stream.p4
    public q4 c(O0 o02, boolean z3) {
        return new o4(this, o02, z3);
    }
}
