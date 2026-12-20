package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p378xd.c;
import p394yd.C;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f31539a = new f();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3385x module = (InterfaceC3385x) obj;
        g.a aVar = g.f31540d;
        Intrinsics.checkNotNullParameter(module, "module");
        List<C> listI = module.N(g.f31542f).I();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listI) {
            if (obj2 instanceof c) {
                arrayList.add(obj2);
            }
        }
        return (c) CollectionsKt.I(arrayList);
    }
}
