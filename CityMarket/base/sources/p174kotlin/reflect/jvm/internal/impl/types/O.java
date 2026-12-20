package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.y;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.d;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p378xd.j;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class O implements p0, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final P f32707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet<P> f32708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32709c;

    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f32710a;

        public a(Function1 function1) {
            this.f32710a = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            P p10 = (P) t10;
            Intrinsics.c(p10);
            Function1 function1 = this.f32710a;
            String string = function1.invoke(p10).toString();
            P p11 = (P) t11;
            Intrinsics.c(p11);
            return p029bd.a.a(string, function1.invoke(p11).toString());
        }
    }

    public O(@NotNull Collection<? extends P> typesToIntersect) {
        Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<P> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f32708b = linkedHashSet;
        this.f32709c = linkedHashSet.hashCode();
    }

    private O(Collection<? extends P> collection, P p10) {
        this(collection);
        this.f32707a = p10;
    }

    @NotNull
    public final Y b() {
        o0.f32825b.getClass();
        o0 o0Var = o0.f32826c;
        EmptyList emptyList = EmptyList.f31207a;
        y.a aVar = y.f10431c;
        LinkedHashSet<P> linkedHashSet = this.f32708b;
        aVar.getClass();
        return T.f(o0Var, this, emptyList, false, y.a.a("member scope for intersection type", linkedHashSet), new N(this));
    }

    @NotNull
    public final String c(@NotNull Function1<? super P, ? extends Object> getProperTypeRelatedToStringify) {
        Intrinsics.checkNotNullParameter(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return CollectionsKt.N(CollectionsKt.e0(this.f32708b, new a(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, new L(getProperTypeRelatedToStringify), 24);
    }

    @NotNull
    public final O d(@Nullable P p10) {
        return new O(this.f32708b, p10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O) {
            return Intrinsics.a(this.f32708b, ((O) obj).f32708b);
        }
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final List<Y> getParameters() {
        return EmptyList.f31207a;
    }

    public final int hashCode() {
        return this.f32709c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final Collection<P> n() {
        return this.f32708b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final j p() {
        j jVarP = this.f32708b.iterator().next().M0().p();
        Intrinsics.checkNotNullExpressionValue(jVarP, "getBuiltIns(...)");
        return jVarP;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @Nullable
    public final InterfaceC3366d q() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final boolean r() {
        return false;
    }

    @NotNull
    public final String toString() {
        return c(M.f32705a);
    }
}
