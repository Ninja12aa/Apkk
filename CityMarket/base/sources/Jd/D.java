package Jd;

import java.util.ArrayList;
import java.util.Iterator;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class D implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f3897a;

    public D(F f10) {
        this.f3897a = f10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        EmptyList emptyListU = this.f3897a.f3900g.u();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(emptyListU, 10));
        Iterator<E> it = emptyListU.iterator();
        while (it.hasNext()) {
            arrayList.add(((Md.t) it.next()).d());
        }
        return arrayList;
    }
}
