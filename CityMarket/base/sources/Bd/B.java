package Bd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class B implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f622a;

    public B(C c10) {
        this.f622a = c10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.j<Object>[] jVarArr = C.f623h;
        C c10 = this.f622a;
        if (c10.isEmpty()) {
            return Zd.l.b.f10414b;
        }
        List<p394yd.C> listI = c10.I();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(listI, 10));
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((p394yd.C) it.next()).s());
        }
        I i10 = c10.f624c;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = c10.f625d;
        ArrayList arrayListW = CollectionsKt.W(new T(i10, cVar), arrayList);
        Zd.b.a aVar = Zd.b.f10375d;
        String str = "package view scope for " + cVar + " in " + i10.getName();
        aVar.getClass();
        return Zd.b.a.a(str, arrayListW);
    }
}
