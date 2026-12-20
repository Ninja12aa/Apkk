package Td;

import A.G;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <H> Collection<H> a(@NotNull Collection<? extends H> collection, @NotNull Function1<? super H, ? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> descriptorByHandle) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        p220ne.l.f33750c.getClass();
        p220ne.l lVarA = ne.l.b.a();
        while (!linkedList.isEmpty()) {
            Object objI = CollectionsKt.I(linkedList);
            p220ne.l.f33750c.getClass();
            p220ne.l lVarA2 = ne.l.b.a();
            ArrayList<G.a> arrayListI = OverridingUtil.i(objI, linkedList, descriptorByHandle, new v(lVarA2));
            Intrinsics.checkNotNullExpressionValue(arrayListI, "extractMembersOverridableInBothWays(...)");
            if (arrayListI.size() == 1 && lVarA2.isEmpty()) {
                Object objY = CollectionsKt.Y(arrayListI);
                Intrinsics.checkNotNullExpressionValue(objY, "single(...)");
                lVarA.add(objY);
            } else {
                G.a.C0000a c0000a = (Object) OverridingUtil.u(arrayListI, descriptorByHandle);
                p174kotlin.reflect.jvm.internal.impl.descriptors.a aVarInvoke = descriptorByHandle.invoke(c0000a);
                for (G.a aVar : arrayListI) {
                    Intrinsics.c(aVar);
                    if (!OverridingUtil.m(aVarInvoke, descriptorByHandle.invoke(aVar))) {
                        lVarA2.add(aVar);
                    }
                }
                if (!lVarA2.isEmpty()) {
                    lVarA.addAll(lVarA2);
                }
                lVarA.add(c0000a);
            }
        }
        return lVarA;
    }
}
