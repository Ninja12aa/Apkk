package j$.util.stream;

import j$.util.Spliterator;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class W2 extends AbstractC1272k0 {
    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        Objects.requireNonNull(d22);
        return EnumC1324u3.SORTED.I(i6) ? d22 : EnumC1324u3.SIZED.I(i6) ? new AbstractC1338x2(d22) : new AbstractC1338x2(d22);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC1324u3.SORTED.I(((AbstractC1231c) n12).f11123m)) {
            return n12.s(spliterator, false, intFunction);
        }
        int[] iArr = (int[]) ((S0) n12.s(spliterator, true, intFunction)).e();
        Arrays.sort(iArr);
        return new C1317t1(iArr);
    }
}
