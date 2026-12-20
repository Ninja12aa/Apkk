package p174kotlin.reflect.jvm.internal.impl.load.java;

import Wd.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3032b;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.k;
import p394yd.InterfaceC3364b;
import p409zd.c;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3007c extends AbstractC3006b<c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3007c(@NotNull A javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    public static List l(g gVar) {
        if (!(gVar instanceof C3032b)) {
            return gVar instanceof k ? C2979o.c(((k) gVar).f32646c.d()) : EmptyList.f31207a;
        }
        Iterable iterable = (Iterable) ((C3032b) gVar).f32642a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            u.q(l((g) it.next()), arrayList);
        }
        return arrayList;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.AbstractC3006b
    public final ArrayList a(Object obj, boolean z10) {
        c cVar = (c) obj;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Map<f, g<?>> mapA = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<f, g<?>> entry : mapA.entrySet()) {
            u.q((!z10 || Intrinsics.a(entry.getKey(), F.f31593b)) ? l(entry.getValue()) : EmptyList.f31207a, arrayList);
        }
        return arrayList;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.AbstractC3006b
    public final p174kotlin.reflect.jvm.internal.impl.name.c e(c cVar) {
        c cVar2 = cVar;
        Intrinsics.checkNotNullParameter(cVar2, "<this>");
        return cVar2.d();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.AbstractC3006b
    public final InterfaceC3364b f(Object obj) {
        c cVar = (c) obj;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        InterfaceC3364b interfaceC3364bD = e.d(cVar);
        Intrinsics.c(interfaceC3364bD);
        return interfaceC3364bD;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.AbstractC3006b
    public final Iterable<c> g(c cVar) {
        p409zd.g annotations;
        c cVar2 = cVar;
        Intrinsics.checkNotNullParameter(cVar2, "<this>");
        InterfaceC3364b interfaceC3364bD = e.d(cVar2);
        return (interfaceC3364bD == null || (annotations = interfaceC3364bD.getAnnotations()) == null) ? EmptyList.f31207a : annotations;
    }
}
