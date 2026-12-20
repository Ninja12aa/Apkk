package p174kotlin.reflect.jvm.internal.impl.types;

import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3047f0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Y f32796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f32797b;

    public C3047f0(@NotNull Y typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.f32796a = typeParameter;
        this.f32797b = m.a(LazyThreadSafetyMode.PUBLICATION, new C3045e0(this));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final Variance a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final w0 b(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    public final boolean c() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final P getType() {
        return (P) this.f32797b.getValue();
    }
}
