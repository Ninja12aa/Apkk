package p174kotlin.reflect.jvm.internal;

import Bd.C0546n;
import Bd.I;
import Dd.d;
import Dd.g;
import Dd.i;
import Dd.j;
import Dd.k;
import Ed.C0610f;
import Gd.c;
import Id.e;
import Id.o;
import Nd.C0931g;
import Nd.k0;
import Yd.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import p046ce.C1514m;
import p046ce.InterfaceC1513l;
import p046ce.InterfaceC1515n;
import p109ge.a;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import p174kotlin.reflect.jvm.internal.impl.builtins.jvm.w;
import p174kotlin.reflect.jvm.internal.impl.load.java.A;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3007c;
import p174kotlin.reflect.jvm.internal.impl.load.java.s;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.D;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.m;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.n;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.p;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p394yd.B;
import p394yd.W;

/* JADX INFO: compiled from: moduleByClassLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap f31388a = new ConcurrentHashMap();

    @NotNull
    public static final j a(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoader = C0610f.d(cls);
        g1 g1Var = new g1(classLoader);
        ConcurrentHashMap concurrentHashMap = f31388a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(g1Var);
        if (weakReference != null) {
            j jVar = (j) weakReference.get();
            if (jVar != null) {
                return jVar;
            }
            concurrentHashMap.remove(g1Var, weakReference);
        }
        j.f1310c.getClass();
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        g kotlinClassFinder = new g(classLoader);
        m.a aVar = m.f31801b;
        ClassLoader classLoader2 = Unit.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
        g jvmBuiltInsKotlinClassFinder = new g(classLoader2);
        d javaClassFinder = new d(classLoader);
        String moduleName = "runtime module for " + classLoader;
        i errorReporter = i.f1309b;
        k javaSourceElementFactory = k.f1313a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
        Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
        LockBasedStorageManager storageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
        JvmBuiltIns jvmBuiltIns = new JvmBuiltIns(storageManager, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
        f fVarL = f.l("<" + moduleName + '>');
        Intrinsics.checkNotNullExpressionValue(fVarL, "special(...)");
        I module = new I(fVarL, storageManager, jvmBuiltIns, null, null, null, 56, null);
        jvmBuiltIns.f37427d.a(new p378xd.k(jvmBuiltIns, module));
        Intrinsics.checkNotNullParameter(module, "moduleDescriptor");
        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.i computation = new p174kotlin.reflect.jvm.internal.impl.builtins.jvm.i(module, true);
        Intrinsics.checkNotNullParameter(computation, "computation");
        jvmBuiltIns.f31499f = computation;
        p deserializedDescriptorResolver = new p();
        o singleModuleClassResolver = new o();
        B notFoundClasses = new B(storageManager, module);
        g1 g1Var2 = g1Var;
        D.a packagePartProvider = D.a.f31716a;
        Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
        Intrinsics.checkNotNullParameter(module, "module");
        ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
        Intrinsics.checkNotNullParameter(singleModuleClassResolver, "singleModuleClassResolver");
        Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
        Hd.p.a DO_NOTHING = Hd.p.f2902a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        Hd.k.a EMPTY = Hd.k.f2895a;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        Hd.j.a aVar2 = Hd.j.a.f2894a;
        EmptyList emptyList = EmptyList.f31207a;
        b bVar = new b(storageManager, emptyList);
        W.a aVar3 = W.a.f38020a;
        c.a aVar4 = c.a.f2466a;
        p378xd.o oVar = new p378xd.o(module, notFoundClasses);
        A.f31577d.getClass();
        A a10 = A.f31578e;
        C3007c c3007c = new C3007c(a10);
        e.a aVar5 = e.a.f3226a;
        k0 k0Var = new k0(new C0931g(aVar5));
        s.a aVar6 = s.a.f31688a;
        p174kotlin.reflect.jvm.internal.impl.types.checker.o.f32774b.getClass();
        p174kotlin.reflect.jvm.internal.impl.types.checker.p pVar = kotlin.reflect.jvm.internal.impl.types.checker.o.a.f32776b;
        Id.j lazyJavaPackageFragmentProvider = new Id.j(new Id.d(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar2, bVar, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar3, aVar4, module, oVar, c3007c, k0Var, aVar6, aVar5, pVar, a10, new n(), null, 8388608, null));
        Rd.e jvmMetadataVersion = Rd.e.f6625g;
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        q qVar = new q(kotlinClassFinder, deserializedDescriptorResolver);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        p174kotlin.reflect.jvm.internal.impl.load.kotlin.j jVar2 = new p174kotlin.reflect.jvm.internal.impl.load.kotlin.j(module, notFoundClasses, storageManager, kotlinClassFinder);
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "<set-?>");
        jVar2.f31785h = jvmMetadataVersion;
        InterfaceC1515n.a aVar7 = InterfaceC1515n.a.f16822a;
        InterfaceC1513l.f16799a.getClass();
        m components = new m(storageManager, module, aVar7, qVar, jVar2, lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, aVar4, InterfaceC1513l.a.f16801b, pVar, new a(C2979o.c(C3063v.f32841a)));
        Intrinsics.checkNotNullParameter(components, "components");
        C1514m c1514m = components.f31802a;
        Intrinsics.checkNotNullParameter(c1514m, "<set-?>");
        deserializedDescriptorResolver.f31811a = c1514m;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        Xd.b bVar2 = new Xd.b(lazyJavaPackageFragmentProvider, EMPTY);
        Intrinsics.checkNotNullParameter(bVar2, "<set-?>");
        singleModuleClassResolver.f3246a = bVar2;
        w wVar = new w(storageManager, jvmBuiltInsKotlinClassFinder, module, notFoundClasses, jvmBuiltIns.K(), jvmBuiltIns.K(), aVar7, pVar, new b(storageManager, emptyList));
        module.G0(module);
        C0546n providerForModuleContent = new C0546n(p174kotlin.collections.p.g(bVar2.f9848a, wVar), "CompositeProvider@RuntimeModuleData for " + module);
        Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
        module.f648h = providerForModuleContent;
        m.a.C0398a c0398a = new m.a.C0398a(components, deserializedDescriptorResolver);
        j jVar3 = new j(c0398a.f31803a.f31802a, new Dd.a(c0398a.f31804b, kotlinClassFinder), null);
        while (true) {
            g1 g1Var3 = g1Var2;
            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
            WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(g1Var3, new WeakReference(jVar3));
            if (weakReference2 == null) {
                return jVar3;
            }
            j jVar4 = (j) weakReference2.get();
            if (jVar4 != null) {
                return jVar4;
            }
            concurrentHashMap3.remove(g1Var3, weakReference2);
            g1Var2 = g1Var3;
            concurrentHashMap2 = concurrentHashMap3;
        }
    }
}
