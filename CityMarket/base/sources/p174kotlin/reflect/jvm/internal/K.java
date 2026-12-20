package p174kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: loaded from: classes3.dex */
public class K implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f31319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.a f31320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W f31321c;

    public K(P p10, W.a aVar, W w10) {
        this.f31319a = p10;
        this.f31320b = aVar;
        this.f31321c = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        InterfaceC3366d interfaceC3366dQ = this.f31319a.M0().q();
        if (!(interfaceC3366dQ instanceof InterfaceC3364b)) {
            throw new W0("Supertype not a class: " + interfaceC3366dQ);
        }
        Class<?> clsK = f1.k((InterfaceC3364b) interfaceC3366dQ);
        W.a aVar = this.f31320b;
        if (clsK == null) {
            throw new W0("Unsupported superclass of " + aVar + ": " + interfaceC3366dQ);
        }
        W w10 = this.f31321c;
        boolean zA = Intrinsics.a(w10.f31373d.getSuperclass(), clsK);
        Class<T> cls = w10.f31373d;
        if (zA) {
            Type genericSuperclass = cls.getGenericSuperclass();
            Intrinsics.c(genericSuperclass);
            return genericSuperclass;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        int iY = C2978n.y(interfaces, clsK);
        if (iY >= 0) {
            Type type = cls.getGenericInterfaces()[iY];
            Intrinsics.c(type);
            return type;
        }
        throw new W0("No superclass of " + aVar + " in Java reflection for " + interfaceC3366dQ);
    }
}
