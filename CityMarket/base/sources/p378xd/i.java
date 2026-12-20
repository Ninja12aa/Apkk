package p378xd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p141ie.d;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.functions.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.n;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.w;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p220ne.a;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p409zd.c;
import p409zd.k;

/* JADX INFO: compiled from: functionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        c cVarA = p10.getAnnotations().a(p.a.f37510r);
        if (cVarA == null) {
            return 0;
        }
        g gVar = (g) I.g(cVarA.a(), p.f37449e);
        Intrinsics.d(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((n) gVar).f32642a).intValue();
    }

    @NotNull
    public static final Y b(@NotNull j builtIns, @NotNull p409zd.g gVar, @Nullable P p10, @NotNull List contextReceiverTypes, @NotNull ArrayList parameterTypes, @NotNull P returnType, boolean z10) {
        InterfaceC3364b interfaceC3364bK;
        p409zd.g gVarA;
        p409zd.g annotations = gVar;
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        ArrayList arrayList = new ArrayList(contextReceiverTypes.size() + parameterTypes.size() + (p10 != null ? 1 : 0) + 1);
        List list = contextReceiverTypes;
        ArrayList arrayList2 = new ArrayList(q.m(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(d.a((P) it.next()));
        }
        arrayList.addAll(arrayList2);
        a.a(arrayList, p10 != null ? d.a(p10) : null);
        int i10 = 0;
        for (Object obj : parameterTypes) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            arrayList.add(d.a((P) obj));
            i10 = i11;
        }
        arrayList.add(d.a(returnType));
        int size = contextReceiverTypes.size() + parameterTypes.size() + (p10 == null ? 0 : 1);
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        if (z10) {
            interfaceC3364bK = builtIns.w(size);
        } else {
            builtIns.getClass();
            f fVar = p.f37445a;
            interfaceC3364bK = builtIns.k("Function" + size);
        }
        InterfaceC3364b interfaceC3364b = interfaceC3364bK;
        Intrinsics.c(interfaceC3364b);
        if (p10 != null) {
            Intrinsics.checkNotNullParameter(annotations, "<this>");
            Intrinsics.checkNotNullParameter(builtIns, "builtIns");
            p174kotlin.reflect.jvm.internal.impl.name.c cVar = p.a.f37509q;
            if (annotations.M0(cVar)) {
                gVarA = annotations;
            } else {
                zd.g.a aVar = p409zd.g.f38359k3;
                ArrayList arrayListU = CollectionsKt.U(annotations, new k(builtIns, cVar, I.f(), false, 8, null));
                aVar.getClass();
                gVarA = zd.g.a.a(arrayListU);
            }
            annotations = gVarA;
        }
        if (!contextReceiverTypes.isEmpty()) {
            int size2 = contextReceiverTypes.size();
            Intrinsics.checkNotNullParameter(annotations, "<this>");
            Intrinsics.checkNotNullParameter(builtIns, "builtIns");
            p174kotlin.reflect.jvm.internal.impl.name.c cVar2 = p.a.f37510r;
            if (!annotations.M0(cVar2)) {
                zd.g.a aVar2 = p409zd.g.f38359k3;
                ArrayList arrayListU2 = CollectionsKt.U(annotations, new k(builtIns, cVar2, H.d(new Pair(p.f37449e, new n(size2))), false, 8, null));
                aVar2.getClass();
                annotations = zd.g.a.a(arrayListU2);
            }
        }
        Intrinsics.checkNotNullParameter(annotations, "<this>");
        return T.d(C3063v.f32841a.a(annotations), interfaceC3364b, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final f c(@NotNull P p10) {
        String str;
        Intrinsics.checkNotNullParameter(p10, "<this>");
        c cVarA = p10.getAnnotations().a(p.a.f37511s);
        if (cVarA == null) {
            return null;
        }
        Object objA0 = CollectionsKt.a0(cVarA.a().values());
        w wVar = objA0 instanceof w ? (w) objA0 : null;
        if (wVar != null && (str = (String) wVar.f32642a) != null) {
            if (!f.k(str)) {
                str = null;
            }
            if (str != null) {
                return f.j(str);
            }
        }
        return null;
    }

    @NotNull
    public static final List<P> d(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        h(p10);
        int iA = a(p10);
        if (iA == 0) {
            return EmptyList.f31207a;
        }
        List<w0> listSubList = p10.K0().subList(0, iA);
        ArrayList arrayList = new ArrayList(q.m(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((w0) it.next()).getType());
        }
        return arrayList;
    }

    @Nullable
    public static final e e(@NotNull InterfaceC3366d interfaceC3366d) {
        Intrinsics.checkNotNullParameter(interfaceC3366d, "<this>");
        if (!(interfaceC3366d instanceof InterfaceC3364b) || !j.J(interfaceC3366d)) {
            return null;
        }
        p174kotlin.reflect.jvm.internal.impl.name.d dVarH = Wd.e.h(interfaceC3366d);
        if (!dVarH.d() || dVarH.c()) {
            return null;
        }
        p174kotlin.reflect.jvm.internal.impl.builtins.functions.f.f31492c.getClass();
        p174kotlin.reflect.jvm.internal.impl.builtins.functions.f fVar = p174kotlin.reflect.jvm.internal.impl.builtins.functions.f.f31493d;
        p174kotlin.reflect.jvm.internal.impl.name.c packageFqName = dVarH.g().b();
        String className = dVarH.f().c();
        Intrinsics.checkNotNullExpressionValue(className, "asString(...)");
        fVar.getClass();
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        kotlin.reflect.jvm.internal.impl.builtins.functions.f.b bVarA = fVar.a(className, packageFqName);
        if (bVarA != null) {
            return bVarA.f31496a;
        }
        return null;
    }

    @Nullable
    public static final P f(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        h(p10);
        if (p10.getAnnotations().a(p.a.f37509q) == null) {
            return null;
        }
        return p10.K0().get(a(p10)).getType();
    }

    @NotNull
    public static final List<w0> g(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        h(p10);
        List<w0> listK0 = p10.K0();
        int iA = a(p10);
        Intrinsics.checkNotNullParameter(p10, "<this>");
        return listK0.subList(((!h(p10) || p10.getAnnotations().a(p.a.f37509q) == null) ? 0 : 1) + iA, listK0.size() - 1);
    }

    public static final boolean h(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(interfaceC3366dQ, "<this>");
        e eVarE = e(interfaceC3366dQ);
        return Intrinsics.a(eVarE, e.a.f31488c) || Intrinsics.a(eVarE, e.d.f31491c);
    }

    public static final boolean i(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        return Intrinsics.a(interfaceC3366dQ != null ? e(interfaceC3366dQ) : null, e.d.f31491c);
    }
}
