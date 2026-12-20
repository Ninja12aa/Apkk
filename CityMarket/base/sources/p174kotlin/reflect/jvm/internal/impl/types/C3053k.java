package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.W;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3053k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3056n f32813a;

    public C3053k(AbstractC3056n abstractC3056n) {
        this.f32813a = abstractC3056n;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC3056n.a supertypes = (AbstractC3056n.a) obj;
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        AbstractC3056n abstractC3056n = this.f32813a;
        W wF = abstractC3056n.f();
        List list = supertypes.f32823a;
        wF.a(abstractC3056n, list, new C3054l(abstractC3056n), new C3055m(abstractC3056n));
        if (list.isEmpty()) {
            P pD = abstractC3056n.d();
            List listC = pD != null ? C2979o.c(pD) : null;
            if (listC == null) {
                listC = EmptyList.f31207a;
            }
            list = listC;
        }
        List<P> listI0 = list instanceof List ? (List) list : null;
        if (listI0 == null) {
            listI0 = CollectionsKt.i0(list);
        }
        List<P> listH = abstractC3056n.h(listI0);
        Intrinsics.checkNotNullParameter(listH, "<set-?>");
        supertypes.f32824b = listH;
        return Unit.f31176a;
    }
}
