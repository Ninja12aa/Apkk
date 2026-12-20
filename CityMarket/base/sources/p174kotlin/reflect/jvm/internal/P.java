package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;

/* JADX INFO: loaded from: classes3.dex */
public class P implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31345a;

    public P(W w10) {
        this.f31345a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W w10 = this.f31345a;
        Collection<c> collectionV = w10.v();
        ArrayList arrayList = new ArrayList(q.m(collectionV, 10));
        Iterator<T> it = collectionV.iterator();
        while (it.hasNext()) {
            arrayList.add(new C3002h0(w10, (c) it.next()));
        }
        return arrayList;
    }
}
