package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p013ad.h;
import p141ie.d;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.Y;

/* JADX INFO: loaded from: classes3.dex */
public class u0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f32840a;

    public u0(v0 v0Var) {
        this.f32840a = v0Var;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        w0 w0VarA;
        v0.b bVar = (v0.b) obj;
        v0.a aVar = v0.f32842e;
        Y y10 = bVar.f32847a;
        v0 v0Var = this.f32840a;
        v0Var.getClass();
        F f10 = bVar.f32848b;
        Set<Y> setC = f10.c();
        if (setC != null && setC.contains(y10.G0())) {
            return v0Var.a(f10);
        }
        Y yU = y10.u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        Intrinsics.checkNotNullParameter(yU, "<this>");
        LinkedHashSet<Y> linkedHashSet = new LinkedHashSet();
        d.d(yU, yU, linkedHashSet, setC);
        int iC = H.c(q.m(linkedHashSet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Y y11 : linkedHashSet) {
            if (setC == null || !setC.contains(y11)) {
                w0VarA = v0Var.f32843a.a(y11, f10, v0Var, v0Var.b(y11, f10.d(y10)));
            } else {
                w0VarA = D0.m(y11, f10);
                Intrinsics.checkNotNullExpressionValue(w0VarA, "makeStarProjection(...)");
            }
            Pair pair = new Pair(y11.k(), w0VarA);
            linkedHashMap.put(pair.f31174a, pair.f31175b);
        }
        TypeSubstitutor typeSubstitutorE = TypeSubstitutor.e(r0.a.b(r0.f32832b, linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorE, "create(...)");
        List<P> upperBounds = y10.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        h hVarC = v0Var.c(typeSubstitutorE, upperBounds, f10);
        if (hVarC.f10804a.isEmpty()) {
            return v0Var.a(f10);
        }
        if (!v0Var.f32844b.f32837b) {
            if (hVarC.f10804a.f10787i == 1) {
                return (P) CollectionsKt.Y(hVarC);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listI0 = CollectionsKt.i0(hVarC);
        ArrayList arrayList = new ArrayList(q.m(listI0, 10));
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            arrayList.add(((P) it.next()).P0());
        }
        return p174kotlin.reflect.jvm.internal.impl.types.checker.d.a(arrayList);
    }
}
