package p174kotlin.reflect.jvm.internal.impl.types;

import p174kotlin.jvm.internal.Intrinsics;
import p409zd.g;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A0 extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f32684b;

    public A0(z0 z0Var) {
        this.f32684b = z0Var;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final g d(g annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f32684b.d(annotations);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final w0 e(P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32684b.e(key);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean f() {
        return this.f32684b.f();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final P g(Variance position, P topLevelType) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f32684b.g(position, topLevelType);
    }
}
