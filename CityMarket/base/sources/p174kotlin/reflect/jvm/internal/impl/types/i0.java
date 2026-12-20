package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.q;

/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends AbstractC3044e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p0 f32807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final l f32808f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(@NotNull q originalTypeVariable, boolean z10, @NotNull p0 constructor) {
        super(originalTypeVariable, z10);
        Intrinsics.checkNotNullParameter(originalTypeVariable, "originalTypeVariable");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        this.f32807e = constructor;
        this.f32808f = originalTypeVariable.p().e().s();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final p0 M0() {
        return this.f32807e;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3044e
    @NotNull
    public final i0 V0(boolean z10) {
        return new i0(this.f32788b, z10, this.f32807e);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3044e, p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return this.f32808f;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Stub (BI): ");
        sb2.append(this.f32788b);
        sb2.append(this.f32789c ? "?" : "");
        return sb2.toString();
    }
}
