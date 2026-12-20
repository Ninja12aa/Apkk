package p174kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p174kotlin.reflect.jvm.internal.impl.types.C3050h;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f32777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final f f32778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final OverridingUtil f32779e;

    public p(@NotNull g kotlinTypeRefiner, @NotNull f kotlinTypePreparator) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        this.f32777c = kotlinTypeRefiner;
        this.f32778d = kotlinTypePreparator;
        OverridingUtil overridingUtilH = OverridingUtil.h(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(overridingUtilH, "createWithTypeRefiner(...)");
        this.f32779e = overridingUtilH;
    }

    public /* synthetic */ p(g gVar, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? f.a.f32755a : fVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.o
    @NotNull
    public final OverridingUtil a() {
        return this.f32779e;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.e
    public final boolean b(@NotNull P a10, @NotNull P b10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        TypeCheckerState typeCheckerStateA = C3041a.a(false, false, null, this.f32778d, this.f32777c, 6);
        F0 a11 = a10.P0();
        F0 b11 = b10.P0();
        Intrinsics.checkNotNullParameter(typeCheckerStateA, "<this>");
        Intrinsics.checkNotNullParameter(a11, "a");
        Intrinsics.checkNotNullParameter(b11, "b");
        C3050h.f32803a.getClass();
        return C3050h.e(typeCheckerStateA, a11, b11);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.o
    @NotNull
    public final g c() {
        return this.f32777c;
    }

    public final boolean d(@NotNull P subtype, @NotNull P supertype) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        TypeCheckerState typeCheckerStateA = C3041a.a(true, false, null, this.f32778d, this.f32777c, 6);
        F0 subType = subtype.P0();
        F0 superType = supertype.P0();
        Intrinsics.checkNotNullParameter(typeCheckerStateA, "<this>");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return C3050h.i(C3050h.f32803a, typeCheckerStateA, subType, superType);
    }
}
