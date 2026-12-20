package Nd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;

/* JADX INFO: renamed from: Nd.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0927c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0928d f5177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p125he.l f5178b;

    public C0927c(AbstractC0928d abstractC0928d, p125he.l lVar) {
        this.f5177a = abstractC0928d;
        this.f5178b = lVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p125he.e eVar;
        p0 p0VarR;
        List<p125he.k> listY;
        p125he.e eVar2;
        AbstractC0928d.a it = (AbstractC0928d.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC0928d abstractC0928d = this.f5177a;
        boolean zI = abstractC0928d.i();
        p125he.l lVar = this.f5178b;
        if ((zI && (eVar2 = it.f5180a) != null && lVar.p0(eVar2)) || (eVar = it.f5180a) == null || (p0VarR = lVar.r(eVar)) == null || (listY = lVar.y(p0VarR)) == null) {
            return null;
        }
        List<p125he.k> list = listY;
        List<p125he.i> listL0 = lVar.l0(it.f5180a);
        Iterator<T> it2 = list.iterator();
        Iterator<T> it3 = listL0.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p174kotlin.collections.q.m(list, 10), p174kotlin.collections.q.m(listL0, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            p125he.k kVar = (p125he.k) it2.next();
            F0 f0G0 = lVar.g0((p125he.i) it3.next());
            p174kotlin.reflect.jvm.internal.impl.load.java.B b10 = it.f5181b;
            arrayList.add(f0G0 == null ? new AbstractC0928d.a(null, b10, kVar) : new AbstractC0928d.a(f0G0, abstractC0928d.c().b(b10, abstractC0928d.d(f0G0)), kVar));
        }
        return arrayList;
    }
}
