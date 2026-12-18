package j$.util.stream;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* loaded from: classes2.dex */
public final class g4 extends u3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BinaryOperator f12626h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f12627i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Supplier f12628j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f12629k;

    @Override // j$.util.stream.u3
    public final p4 D0() {
        return new h4(this.f12628j, this.f12627i, this.f12626h);
    }

    @Override // j$.util.stream.u3, j$.util.stream.f8
    public final int w() {
        Set<Collector.Characteristics> characteristics = this.f12629k.f12646a.characteristics();
        if (characteristics != null && !characteristics.isEmpty()) {
            HashSet hashSet = new HashSet();
            Collector.Characteristics next = characteristics.iterator().next();
            if (next instanceof h) {
                Iterator<Collector.Characteristics> it = characteristics.iterator();
                while (it.hasNext()) {
                    try {
                        h hVar = (h) it.next();
                        hashSet.add(hVar == null ? null : hVar == h.CONCURRENT ? Collector.Characteristics.CONCURRENT : hVar == h.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH);
                    } catch (ClassCastException e6) {
                        j$.util.h.a(e6, "java.util.stream.Collector.Characteristics");
                        throw null;
                    }
                }
            } else {
                if (!(next instanceof Collector.Characteristics)) {
                    j$.util.h.a(next.getClass(), "java.util.stream.Collector.Characteristics");
                    throw null;
                }
                Iterator<Collector.Characteristics> it2 = characteristics.iterator();
                while (it2.hasNext()) {
                    try {
                        Collector.Characteristics next2 = it2.next();
                        hashSet.add(next2 == null ? null : next2 == Collector.Characteristics.CONCURRENT ? h.CONCURRENT : next2 == Collector.Characteristics.UNORDERED ? h.UNORDERED : h.IDENTITY_FINISH);
                    } catch (ClassCastException e7) {
                        j$.util.h.a(e7, "java.util.stream.Collector.Characteristics");
                        throw null;
                    }
                }
            }
            characteristics = hashSet;
        }
        if (characteristics.contains(h.UNORDERED)) {
            return z6.f12914r;
        }
        return 0;
    }

    public g4(a7 a7Var, BinaryOperator binaryOperator, BiConsumer biConsumer, Supplier supplier, i iVar) {
        this.f12626h = binaryOperator;
        this.f12627i = biConsumer;
        this.f12628j = supplier;
        this.f12629k = iVar;
    }
}
