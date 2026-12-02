package j$.util.stream;

import j$.util.Spliterator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class Y2 extends AbstractC1318t2 {

    /* renamed from: s, reason: collision with root package name */
    public final boolean f11081s;

    /* renamed from: t, reason: collision with root package name */
    public final Comparator f11082t;

    public Y2(AbstractC1328v2 abstractC1328v2) {
        super(abstractC1328v2, EnumC1324u3.f11292q | EnumC1324u3.f11290o);
        this.f11081s = true;
        this.f11082t = Comparator.naturalOrder();
    }

    public Y2(AbstractC1328v2 abstractC1328v2, Comparator comparator) {
        super(abstractC1328v2, EnumC1324u3.f11292q | EnumC1324u3.f11291p);
        this.f11081s = false;
        Objects.requireNonNull(comparator);
        this.f11082t = comparator;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        Objects.requireNonNull(d22);
        if (EnumC1324u3.SORTED.I(i6) && this.f11081s) {
            return d22;
        }
        if (EnumC1324u3.SIZED.I(i6)) {
            return new R2(d22, this.f11082t);
        }
        return new R2(d22, this.f11082t);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC1324u3.SORTED.I(((AbstractC1231c) n12).f11123m) && this.f11081s) {
            return n12.s(spliterator, false, intFunction);
        }
        Object[] d6 = n12.s(spliterator, true, intFunction).d(intFunction);
        Arrays.sort(d6, this.f11082t);
        return new Z0(d6);
    }
}
