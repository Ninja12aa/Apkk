package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f13340a = new f();

    /* renamed from: b, reason: collision with root package name */
    private static final a f13341b = new a(null, null, null);

    /* renamed from: c, reason: collision with root package name */
    private static a f13342c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Method f13343a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f13344b;

        /* renamed from: c, reason: collision with root package name */
        public final Method f13345c;

        public a(Method method, Method method2, Method method3) {
            this.f13343a = method;
            this.f13344b = method2;
            this.f13345c = method3;
        }
    }

    private f() {
    }

    private final a a(kotlin.coroutines.jvm.internal.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f13342c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f13341b;
            f13342c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.coroutines.jvm.internal.a aVar) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        s5.h.f(aVar, "continuation");
        a aVar2 = f13342c;
        if (aVar2 == null) {
            aVar2 = a(aVar);
        }
        if (aVar2 != f13341b && (method = aVar2.f13343a) != null && (invoke = method.invoke(aVar.getClass(), null)) != null && (method2 = aVar2.f13344b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = aVar2.f13345c;
            if (method3 != null) {
                obj = method3.invoke(invoke2, null);
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }
}
