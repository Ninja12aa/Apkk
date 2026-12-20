package Kd;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.M;
import p174kotlin.collections.O;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import p174kotlin.reflect.jvm.internal.impl.types.F;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p394yd.Y;

/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TypeUsage f4396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final JavaTypeFlexibility f4397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Set<Y> f4400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.types.Y f4401i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z10, boolean z11, @Nullable Set<? extends Y> set, @Nullable p174kotlin.reflect.jvm.internal.impl.types.Y y10) {
        super(howThisTypeIsUsed, set, y10);
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        this.f4396d = howThisTypeIsUsed;
        this.f4397e = flexibility;
        this.f4398f = z10;
        this.f4399g = z11;
        this.f4400h = set;
        this.f4401i = y10;
    }

    public /* synthetic */ a(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z10, boolean z11, Set set, p174kotlin.reflect.jvm.internal.impl.types.Y y10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i10 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : y10);
    }

    public static a e(a aVar, JavaTypeFlexibility javaTypeFlexibility, boolean z10, Set set, p174kotlin.reflect.jvm.internal.impl.types.Y y10, int i10) {
        TypeUsage howThisTypeIsUsed = aVar.f4396d;
        if ((i10 & 2) != 0) {
            javaTypeFlexibility = aVar.f4397e;
        }
        JavaTypeFlexibility flexibility = javaTypeFlexibility;
        if ((i10 & 4) != 0) {
            z10 = aVar.f4398f;
        }
        boolean z11 = z10;
        boolean z12 = aVar.f4399g;
        if ((i10 & 16) != 0) {
            set = aVar.f4400h;
        }
        Set set2 = set;
        if ((i10 & 32) != 0) {
            y10 = aVar.f4401i;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z11, z12, set2, y10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.types.Y a() {
        return this.f4401i;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F
    @NotNull
    public final TypeUsage b() {
        return this.f4396d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F
    @Nullable
    public final Set<Y> c() {
        return this.f4400h;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F
    public final F d(Y typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Set<Y> set = this.f4400h;
        return e(this, null, false, set != null ? O.g(set, typeParameter) : M.b(typeParameter), null, 47);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F
    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(aVar.f4401i, this.f4401i) && aVar.f4396d == this.f4396d && aVar.f4397e == this.f4397e && aVar.f4398f == this.f4398f && aVar.f4399g == this.f4399g;
    }

    @NotNull
    public final a f(@NotNull JavaTypeFlexibility flexibility) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return e(this, flexibility, false, null, null, 61);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F
    public final int hashCode() {
        p174kotlin.reflect.jvm.internal.impl.types.Y y10 = this.f4401i;
        int iHashCode = y10 != null ? y10.hashCode() : 0;
        int iHashCode2 = this.f4396d.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.f4397e.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i10 = (iHashCode3 * 31) + (this.f4398f ? 1 : 0) + iHashCode3;
        return (i10 * 31) + (this.f4399g ? 1 : 0) + i10;
    }

    @NotNull
    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f4396d + ", flexibility=" + this.f4397e + ", isRaw=" + this.f4398f + ", isForAnnotationParameter=" + this.f4399g + ", visitedTypeParameters=" + this.f4400h + ", defaultType=" + this.f4401i + ')';
    }
}
