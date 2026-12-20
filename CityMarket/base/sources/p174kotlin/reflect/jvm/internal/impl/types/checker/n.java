package p174kotlin.reflect.jvm.internal.impl.types.checker;

import Ud.b;
import java.util.Collection;
import java.util.List;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p141ie.d;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p378xd.j;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final w0 f32769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Function0<? extends List<? extends F0>> f32770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final n f32771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Y f32772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f32773e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(@NotNull w0 projection, @NotNull List<? extends F0> supertypes, @Nullable n nVar) {
        this(projection, new k(supertypes), nVar, null, 8, null);
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
    }

    public /* synthetic */ n(w0 w0Var, List list, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(w0Var, list, (i10 & 4) != 0 ? null : nVar);
    }

    public n(@NotNull w0 projection, @Nullable Function0<? extends List<? extends F0>> function0, @Nullable n nVar, @Nullable Y y10) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f32769a = projection;
        this.f32770b = function0;
        this.f32771c = nVar;
        this.f32772d = y10;
        this.f32773e = m.a(LazyThreadSafetyMode.PUBLICATION, new j(this));
    }

    public /* synthetic */ n(w0 w0Var, Function0 function0, n nVar, Y y10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(w0Var, (i10 & 2) != 0 ? null : function0, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : y10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        n nVar = (n) obj;
        n nVar2 = this.f32771c;
        if (nVar2 == null) {
            nVar2 = this;
        }
        n nVar3 = nVar.f32771c;
        if (nVar3 != null) {
            obj = nVar3;
        }
        return nVar2 == obj;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final List<Y> getParameters() {
        return EmptyList.f31207a;
    }

    public final int hashCode() {
        n nVar = this.f32771c;
        return nVar != null ? nVar.hashCode() : super.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final Collection n() {
        Collection collection = (List) this.f32773e.getValue();
        if (collection == null) {
            collection = EmptyList.f31207a;
        }
        return collection;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final j p() {
        P type = this.f32769a.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return d.e(type);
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
        return "CapturedType(" + this.f32769a + ')';
    }

    @Override // Ud.b
    @NotNull
    public final w0 u() {
        return this.f32769a;
    }
}
