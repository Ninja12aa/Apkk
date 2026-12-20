package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.c;
import p409zd.g;
import p409zd.i;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3059q extends m0<C3059q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f32827a;

    public C3059q(@NotNull g annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.f32827a = annotations;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.m0
    public final C3059q a(m0 m0Var) {
        C3059q c3059q = (C3059q) m0Var;
        return c3059q == null ? this : new C3059q(i.a(this.f32827a, c3059q.f32827a));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.m0
    @NotNull
    public final c<? extends C3059q> b() {
        return J.f31221a.b(C3059q.class);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.m0
    public final C3059q c(m0 m0Var) {
        if (Intrinsics.a((C3059q) m0Var, this)) {
            return this;
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C3059q) {
            return Intrinsics.a(((C3059q) obj).f32827a, this.f32827a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32827a.hashCode();
    }
}
