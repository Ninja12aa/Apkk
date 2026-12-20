package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: loaded from: classes3.dex */
public class T0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U0 f31363a;

    public T0(U0 u10) {
        this.f31363a = u10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<P> upperBounds = this.f31363a.f31367a.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<P> list = upperBounds;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new S0((P) it.next(), null, 2, null));
        }
        return arrayList;
    }
}
