package Hd;

import java.util.Map;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;

/* JADX INFO: loaded from: classes3.dex */
public class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f2896a;

    public l(m mVar) {
        this.f2896a = mVar;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.jvm.internal.impl.resolve.constants.k kVar;
        KotlinRetention kotlinRetention;
        p174kotlin.reflect.j<Object>[] jVarArr = m.f2897h;
        g gVar = g.f2888a;
        Md.b bVar = this.f2896a.f2880d;
        gVar.getClass();
        Map mapD = null;
        Md.m mVar = bVar instanceof Md.m ? (Md.m) bVar : null;
        if (mVar == null || (kotlinRetention = (KotlinRetention) g.f2890c.get(mVar.d().c())) == null) {
            kVar = null;
        } else {
            kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVar = xd.p.a.f37515w;
            aVar.getClass();
            p174kotlin.reflect.jvm.internal.impl.name.b bVarB = kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar);
            p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(kotlinRetention.name());
            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
            kVar = new p174kotlin.reflect.jvm.internal.impl.resolve.constants.k(bVarB, fVarJ);
        }
        if (kVar != null) {
            e.f2882a.getClass();
            mapD = H.d(new Pair(e.f2885d, kVar));
        }
        return mapD == null ? I.f() : mapD;
    }
}
