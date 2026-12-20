package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.HashMap;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3020a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3024e f31732a;

    public C3020a(AbstractC3024e abstractC3024e) {
        this.f31732a = abstractC3024e;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        x kotlinClass = (x) obj;
        int i10 = AbstractC3024e.f31742d;
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        AbstractC3024e abstractC3024e = this.f31732a;
        abstractC3024e.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        C3023d c3023d = new C3023d(abstractC3024e, map, kotlinClass, map3, map2);
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        kotlinClass.b(c3023d);
        return new C3027h(map, map2, map3);
    }
}
