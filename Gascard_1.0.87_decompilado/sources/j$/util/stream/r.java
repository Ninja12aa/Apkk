package j$.util.stream;

import j$.util.Spliterator;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class r extends AbstractC1318t2 {
    public static C1223a1 b0(N1 n12, Spliterator spliterator) {
        C1276l c1276l = new C1276l(3);
        C1291o c1291o = new C1291o(0);
        return new C1223a1((Collection) new S1(EnumC1329v3.REFERENCE, new C1291o(1), c1291o, c1276l, 3).d(n12, spliterator));
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        AbstractC1231c abstractC1231c = (AbstractC1231c) n12;
        if (EnumC1324u3.DISTINCT.I(abstractC1231c.f11123m)) {
            return n12.s(spliterator, false, intFunction);
        }
        if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
            return b0(n12, spliterator);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        new X(new C1286n(0, atomicBoolean, concurrentHashMap), false).d(n12, spliterator);
        Collection keySet = concurrentHashMap.keySet();
        if (atomicBoolean.get()) {
            HashSet hashSet = new HashSet(keySet);
            hashSet.add(null);
            keySet = hashSet;
        }
        return new C1223a1(keySet);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator V(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        if (EnumC1324u3.DISTINCT.I(abstractC1231c.f11123m)) {
            return abstractC1231c.O(spliterator);
        }
        if (EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
            return b0(abstractC1231c, spliterator).spliterator();
        }
        return new D3(abstractC1231c.O(spliterator), new ConcurrentHashMap());
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        Objects.requireNonNull(d22);
        if (EnumC1324u3.DISTINCT.I(i6)) {
            return d22;
        }
        if (EnumC1324u3.SORTED.I(i6)) {
            return new C1296p(d22);
        }
        return new C1301q(d22);
    }
}
