package p174kotlin.reflect.jvm.internal;

import Bd.r;
import Dd.a;
import Dd.f;
import Ed.C0610f;
import Zd.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p078ee.E;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.p;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.w;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3083q0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3090u0.a f32894a;

    public C3083q0(C3090u0.a aVar) {
        this.f32894a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        ?? C10;
        j<Object>[] jVarArr = C3090u0.a.f32907g;
        C3090u0.a aVar = this.f32894a;
        aVar.getClass();
        j<Object> jVar = C3090u0.a.f32907g[0];
        f fileClass = (f) aVar.f32908c.invoke();
        if (fileClass == null) {
            return l.b.f10414b;
        }
        j<Object> jVar2 = KDeclarationContainerImpl.b.f31326b[0];
        Object objInvoke = aVar.f31327a.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        a aVar2 = ((Dd.j) objInvoke).f1312b;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(fileClass, "fileClass");
        ConcurrentHashMap<b, l> concurrentHashMap = aVar2.f1299c;
        Class<?> cls = fileClass.f1304a;
        b bVarA = C0610f.a(cls);
        l lVar = concurrentHashMap.get(bVarA);
        if (lVar == null) {
            b bVarA2 = C0610f.a(cls);
            KotlinClassHeader kotlinClassHeader = fileClass.f1305b;
            KotlinClassHeader.Kind kind = kotlinClassHeader.f31749a;
            KotlinClassHeader.Kind kind2 = KotlinClassHeader.Kind.MULTIFILE_CLASS;
            p pVar = aVar2.f1297a;
            if (kind == kind2) {
                String[] strArr = kind == kind2 ? kotlinClassHeader.f31751c : null;
                List<String> listB = strArr != null ? p174kotlin.collections.l.b(strArr) : null;
                if (listB == null) {
                    listB = EmptyList.f31207a;
                }
                C10 = new ArrayList();
                for (String str : listB) {
                    b.a aVar3 = b.f32384d;
                    c cVar = new c(Xd.c.d(str).f9850a.replace('/', '.'));
                    Intrinsics.checkNotNullExpressionValue(cVar, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    aVar3.getClass();
                    x xVarA = w.a(aVar2.f1298b, b.a.b(cVar), p220ne.c.a(pVar.c().f16804c));
                    if (xVarA != null) {
                        C10.add(xVarA);
                    }
                }
            } else {
                C10 = C2979o.c(fileClass);
            }
            InterfaceC3385x interfaceC3385x = pVar.c().f16803b;
            c cVar2 = bVarA2.f32385a;
            r rVar = new r(interfaceC3385x, cVar2);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) C10).iterator();
            while (it.hasNext()) {
                E eA = pVar.a(rVar, (x) it.next());
                if (eA != null) {
                    arrayList.add(eA);
                }
            }
            List listI0 = CollectionsKt.i0(arrayList);
            Zd.b.f10375d.getClass();
            l lVarA = Zd.b.a.a("package " + cVar2 + " (" + fileClass + ')', listI0);
            l lVarPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, lVarA);
            lVar = lVarPutIfAbsent == null ? lVarA : lVarPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(lVar, "getOrPut(...)");
        return lVar;
    }
}
