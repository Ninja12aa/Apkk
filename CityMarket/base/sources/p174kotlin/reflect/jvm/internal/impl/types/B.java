package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p409zd.g;

/* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f32685d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final z0 f32686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final z0 f32687c;

    /* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private B(z0 z0Var, z0 z0Var2) {
        this.f32686b = z0Var;
        this.f32687c = z0Var2;
    }

    public /* synthetic */ B(z0 z0Var, z0 z0Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z0Var, z0Var2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean a() {
        return this.f32686b.a() || this.f32687c.a();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean b() {
        return this.f32686b.b() || this.f32687c.b();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @NotNull
    public final g d(@NotNull g annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f32687c.d(this.f32686b.d(annotations));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @Nullable
    public final w0 e(@NotNull P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        w0 w0VarE = this.f32686b.e(key);
        return w0VarE == null ? this.f32687c.e(key) : w0VarE;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @NotNull
    public final P g(@NotNull Variance position, @NotNull P topLevelType) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f32687c.g(position, this.f32686b.g(position, topLevelType));
    }
}
