package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: loaded from: classes3.dex */
public class N implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f32706a;

    public N(O o10) {
        this.f32706a = o10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g kotlinTypeRefiner = (g) obj;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        O o10 = this.f32706a;
        o10.getClass();
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        LinkedHashSet<P> linkedHashSet = o10.f32708b;
        ArrayList arrayList = new ArrayList(q.m(linkedHashSet, 10));
        Iterator<T> it = linkedHashSet.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            arrayList.add(((P) it.next()).O0(kotlinTypeRefiner));
            z10 = true;
        }
        O oD = null;
        if (z10) {
            P p10 = o10.f32707a;
            oD = new O(arrayList).d(p10 != null ? p10.O0(kotlinTypeRefiner) : null);
        }
        if (oD != null) {
            o10 = oD;
        }
        return o10.b();
    }
}
