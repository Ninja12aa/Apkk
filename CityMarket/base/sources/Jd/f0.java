package Jd;

import Bd.AbstractC0535c;
import J5.w5;
import Nd.i0;
import Nd.k0;
import Nd.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: LazyJavaTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends AbstractC0535c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Id.k f3983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Md.x f3984l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(@NotNull Id.k c10, @NotNull Md.x javaTypeParameter, int i10, @NotNull InterfaceC3369g containingDeclaration) {
        super(c10.f3236a.f3202a, containingDeclaration, new Id.g(c10, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.INVARIANT, false, i10, p394yd.T.f38018a, c10.f3236a.f3214m);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        this.f3983k = c10;
        this.f3984l = javaTypeParameter;
    }

    @Override // Bd.AbstractC0541i
    @NotNull
    public final List<p174kotlin.reflect.jvm.internal.impl.types.P> G0(@NotNull List<? extends p174kotlin.reflect.jvm.internal.impl.types.P> bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Id.k context = this.f3983k;
        k0 k0Var = context.f3236a.f3219r;
        k0Var.getClass();
        Intrinsics.checkNotNullParameter(this, "typeParameter");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends p174kotlin.reflect.jvm.internal.impl.types.P> list = bounds;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
        for (p174kotlin.reflect.jvm.internal.impl.types.P p10 : list) {
            i0 predicate = i0.f5209a;
            Intrinsics.checkNotNullParameter(p10, "<this>");
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            if (!D0.c(p10, predicate)) {
                p174kotlin.reflect.jvm.internal.impl.types.P pA = k0Var.a(new m0(this, false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), p10, EmptyList.f31207a, null, false);
                if (pA != null) {
                    p10 = pA;
                }
            }
            arrayList.add(p10);
        }
        return arrayList;
    }

    @Override // Bd.AbstractC0541i
    public final void K0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // Bd.AbstractC0541i
    @NotNull
    public final List<p174kotlin.reflect.jvm.internal.impl.types.P> L0() {
        Collection<Md.j> upperBounds = this.f3984l.getUpperBounds();
        boolean zIsEmpty = upperBounds.isEmpty();
        Id.k kVar = this.f3983k;
        if (zIsEmpty) {
            p174kotlin.reflect.jvm.internal.impl.types.Y yE = kVar.f3236a.f3216o.p().e();
            Intrinsics.checkNotNullExpressionValue(yE, "getAnyType(...)");
            p174kotlin.reflect.jvm.internal.impl.types.Y yP = kVar.f3236a.f3216o.p().p();
            Intrinsics.checkNotNullExpressionValue(yP, "getNullableAnyType(...)");
            return C2979o.c(p174kotlin.reflect.jvm.internal.impl.types.T.b(yE, yP));
        }
        Collection<Md.j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(kVar.f3239d.d((Md.j) it.next(), w5.g(TypeUsage.COMMON, false, false, this, 3)));
        }
        return arrayList;
    }
}
