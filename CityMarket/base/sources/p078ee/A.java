package p078ee;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import p046ce.J;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p220ne.a;
import p252pe.p;
import p252pe.t;

/* JADX INFO: loaded from: classes3.dex */
public class A implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y.b f27009a;

    public A(y.b bVar) {
        this.f27009a = bVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listM;
        f it = (f) obj;
        j<Object>[] jVarArr = y.b.f27103j;
        Intrinsics.checkNotNullParameter(it, "it");
        y.b bVar = this.f27009a;
        LinkedHashMap linkedHashMap = bVar.f27105b;
        g.a PARSER = g.f32190v;
        Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
        byte[] bArr = (byte[]) linkedHashMap.get(it);
        y yVar = bVar.f27112i;
        Collection<g> collection = (bArr == null || (listM = t.m(p.e(new y.b.a(PARSER, new ByteArrayInputStream(bArr), yVar)))) == null) ? EmptyList.f31207a : listM;
        ArrayList arrayList = new ArrayList(collection.size());
        for (g gVar : collection) {
            J j10 = yVar.f27099b.f16831i;
            Intrinsics.c(gVar);
            arrayList.add(j10.f(gVar));
        }
        yVar.k(arrayList, it);
        return a.b(arrayList);
    }
}
