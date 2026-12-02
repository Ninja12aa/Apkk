package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final class L implements b4 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10983a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10984b;

    /* renamed from: c, reason: collision with root package name */
    public final Predicate f10985c;

    /* renamed from: d, reason: collision with root package name */
    public final Supplier f10986d;

    public L(boolean z3, EnumC1329v3 enumC1329v3, Object obj, Predicate predicate, Supplier supplier) {
        this.f10983a = (z3 ? 0 : EnumC1324u3.f11293r) | EnumC1324u3.f11296u;
        this.f10984b = obj;
        this.f10985c = predicate;
        this.f10986d = supplier;
    }

    @Override // j$.util.stream.b4
    public final int e() {
        return this.f10983a;
    }

    @Override // j$.util.stream.b4
    public final Object a(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        c4 c4Var = (c4) this.f10986d.get();
        abstractC1231c.M(spliterator, c4Var);
        Object obj = c4Var.get();
        return obj != null ? obj : this.f10984b;
    }

    @Override // j$.util.stream.b4
    public final Object d(N1 n12, Spliterator spliterator) {
        AbstractC1231c abstractC1231c = (AbstractC1231c) n12;
        return new T(this, EnumC1324u3.ORDERED.I(abstractC1231c.f11123m), abstractC1231c, spliterator).invoke();
    }
}
