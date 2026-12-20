package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3054l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3056n f32819a;

    public C3054l(AbstractC3056n abstractC3056n) {
        this.f32819a = abstractC3056n;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection<P> collectionN;
        p0 it = (p0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f32819a.getClass();
        AbstractC3056n abstractC3056n = it instanceof AbstractC3056n ? (AbstractC3056n) it : null;
        if (abstractC3056n != null) {
            collectionN = CollectionsKt.V(abstractC3056n.e(false), abstractC3056n.f32822b.invoke().f32823a);
        } else {
            collectionN = it.n();
            Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        }
        return collectionN;
    }
}
