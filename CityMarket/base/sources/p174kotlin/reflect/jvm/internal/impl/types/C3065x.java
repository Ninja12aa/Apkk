package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p409zd.g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C3065x extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final z0 f32852b;

    public C3065x(@NotNull z0 substitution) {
        Intrinsics.checkNotNullParameter(substitution, "substitution");
        this.f32852b = substitution;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean a() {
        return this.f32852b.a();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public boolean b() {
        return this.f32852b.b();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @NotNull
    public final g d(@NotNull g annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f32852b.d(annotations);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @Nullable
    public w0 e(@NotNull P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32852b.e(key);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean f() {
        return this.f32852b.f();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @NotNull
    public final P g(@NotNull Variance position, @NotNull P topLevelType) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f32852b.g(position, topLevelType);
    }
}
