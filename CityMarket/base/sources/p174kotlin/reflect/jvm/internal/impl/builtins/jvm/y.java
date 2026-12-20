package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p141ie.d;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.q0;
import p174kotlin.reflect.jvm.internal.impl.types.r0;
import p394yd.InterfaceC3364b;
import p394yd.Y;

/* JADX INFO: compiled from: mappingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y {
    @NotNull
    public static final q0 a(@NotNull InterfaceC3364b from, @NotNull InterfaceC3364b to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        from.v().size();
        to.v().size();
        r0.a aVar = r0.f32832b;
        List<Y> listV = from.v();
        Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
        List<Y> list = listV;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y) it.next()).k());
        }
        List<Y> listV2 = to.v();
        Intrinsics.checkNotNullExpressionValue(listV2, "getDeclaredTypeParameters(...)");
        List<Y> list2 = listV2;
        ArrayList arrayList2 = new ArrayList(q.m(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.types.Y yU = ((Y) it2.next()).u();
            Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
            arrayList2.add(d.a(yU));
        }
        return r0.a.b(aVar, I.n(CollectionsKt.n0(arrayList, arrayList2)));
    }
}
