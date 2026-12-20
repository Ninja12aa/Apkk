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
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p220ne.a;
import p252pe.p;
import p252pe.t;

/* JADX INFO: loaded from: classes3.dex */
public class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y.b f27116a;

    public z(y.b bVar) {
        this.f27116a = bVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listM;
        f it = (f) obj;
        j<Object>[] jVarArr = y.b.f27103j;
        Intrinsics.checkNotNullParameter(it, "it");
        y.b bVar = this.f27116a;
        LinkedHashMap linkedHashMap = bVar.f27104a;
        d.a PARSER = d.f32122v;
        Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
        byte[] bArr = (byte[]) linkedHashMap.get(it);
        y yVar = bVar.f27112i;
        Collection<d> collection = (bArr == null || (listM = t.m(p.e(new y.b.a(PARSER, new ByteArrayInputStream(bArr), yVar)))) == null) ? EmptyList.f31207a : listM;
        ArrayList arrayList = new ArrayList(collection.size());
        for (d dVar : collection) {
            J j10 = yVar.f27099b.f16831i;
            Intrinsics.c(dVar);
            G gE = j10.e(dVar);
            if (!yVar.r(gE)) {
                gE = null;
            }
            if (gE != null) {
                arrayList.add(gE);
            }
        }
        yVar.j(arrayList, it);
        return a.b(arrayList);
    }
}
