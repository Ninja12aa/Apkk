package p062de;

import Ad.c;
import B.l;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p046ce.A;
import p046ce.C1506e;
import p046ce.C1514m;
import p046ce.C1517p;
import p046ce.InterfaceC1513l;
import p046ce.InterfaceC1515n;
import p046ce.InterfaceC1522v;
import p046ce.InterfaceC1523w;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p378xd.p;
import p394yd.B;
import p394yd.D;
import p394yd.G;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p378xd.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final d f26606b = new d();

    /* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
    public /* synthetic */ class a extends C2986p implements Function1<String, InputStream> {
        public a(Object obj) {
            super(1, obj, d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final InputStream invoke(String str) {
            String p10 = str;
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((d) this.receiver).getClass();
            return d.a(p10);
        }
    }

    @Override // p378xd.b
    @NotNull
    public D a(@NotNull n storageManager, @NotNull InterfaceC3385x module, @NotNull Iterable<? extends Ad.b> classDescriptorFactories, @NotNull c platformDependentDeclarationFilter, @NotNull Ad.a additionalClassPartsProvider, boolean z10) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "builtInsModule");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<p174kotlin.reflect.jvm.internal.impl.name.c> packageFqNames = p.f37461q;
        a loadResource = new a(this.f26606b);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(packageFqNames, "packageFqNames");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList(q.m(packageFqNames, 10));
        for (p174kotlin.reflect.jvm.internal.impl.name.c cVar : packageFqNames) {
            p062de.a.f26605q.getClass();
            String strA = p062de.a.a(cVar);
            InputStream inputStream = (InputStream) loadResource.invoke(strA);
            if (inputStream == null) {
                throw new IllegalStateException(l.k("Resource not found in classpath: ", strA));
            }
            c.f26607m.getClass();
            arrayList.add(c.a.a(cVar, storageManager, module, inputStream, z10));
        }
        G g10 = new G(arrayList);
        B b10 = new B(storageManager, module);
        InterfaceC1515n.a aVar = InterfaceC1515n.a.f16822a;
        C1517p c1517p = new C1517p(g10);
        p062de.a aVar2 = p062de.a.f26605q;
        C1506e c1506e = new C1506e(module, b10, aVar2);
        A.a aVar3 = A.a.f16710a;
        InterfaceC1522v.a DO_NOTHING = InterfaceC1522v.f16842a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        Gd.c.a aVar4 = Gd.c.a.f2466a;
        InterfaceC1523w.a aVar5 = InterfaceC1523w.a.f16843a;
        InterfaceC1513l.f16799a.getClass();
        C1514m c1514m = new C1514m(storageManager, module, aVar, c1517p, c1506e, g10, aVar3, DO_NOTHING, aVar4, aVar5, classDescriptorFactories, b10, InterfaceC1513l.a.f16801b, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar2.f16393a, null, new Yd.b(storageManager, EmptyList.f31207a), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).K0(c1514m);
        }
        return g10;
    }
}
