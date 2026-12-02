package j$.util.stream;

import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class m extends a5 {
    public static j2 T0(u3 u3Var, j$.util.i1 i1Var) {
        j$.time.format.a aVar = new j$.time.format.a(12);
        j$.time.format.a aVar2 = new j$.time.format.a(13);
        j$.time.format.a aVar3 = new j$.time.format.a(14);
        Objects.requireNonNull(aVar);
        Objects.requireNonNull(aVar2);
        Objects.requireNonNull(aVar3);
        return new j2((Collection) new z3(a7.REFERENCE, aVar3, aVar2, aVar, 3).j(u3Var, i1Var));
    }

    @Override // j$.util.stream.a
    public final e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        a aVar = (a) u3Var;
        if (z6.DISTINCT.k(aVar.f12535m)) {
            return u3Var.k0(i1Var, false, intFunction);
        }
        if (z6.ORDERED.k(aVar.f12535m)) {
            return T0(u3Var, i1Var);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        j$.util.concurrent.t tVar = new j$.util.concurrent.t(4, atomicBoolean, concurrentHashMap);
        Objects.requireNonNull(tVar);
        new o0(tVar, false).a(u3Var, i1Var);
        Set keySet = concurrentHashMap.keySet();
        if (atomicBoolean.get()) {
            HashSet hashSet = new HashSet(keySet);
            hashSet.add(null);
            keySet = hashSet;
        }
        return new j2(keySet);
    }

    @Override // j$.util.stream.a
    public final j$.util.i1 N0(a aVar, j$.util.i1 i1Var) {
        if (z6.DISTINCT.k(aVar.f12535m)) {
            return aVar.G0(i1Var);
        }
        if (z6.ORDERED.k(aVar.f12535m)) {
            return T0(aVar, i1Var).spliterator();
        }
        return new i7(aVar.G0(i1Var), new ConcurrentHashMap());
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        Objects.requireNonNull(k5Var);
        if (z6.DISTINCT.k(i6)) {
            return k5Var;
        }
        if (z6.SORTED.k(i6)) {
            return new k(k5Var);
        }
        return new l(k5Var);
    }
}
