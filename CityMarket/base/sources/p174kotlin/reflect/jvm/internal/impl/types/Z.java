package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p093fe.f;
import p093fe.j;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Z extends Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p0 f32740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<w0> f32741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final l f32743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Function1<g, Y> f32744f;

    /* JADX WARN: Multi-variable type inference failed */
    public Z(@NotNull p0 constructor, @NotNull List<? extends w0> arguments, boolean z10, @NotNull l memberScope, @NotNull Function1<? super g, ? extends Y> refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        this.f32740b = constructor;
        this.f32741c = arguments;
        this.f32742d = z10;
        this.f32743e = memberScope;
        this.f32744f = refinedTypeFactory;
        if (!(memberScope instanceof f) || (memberScope instanceof j)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return this.f32741c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        o0.f32825b.getClass();
        return o0.f32826c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final p0 M0() {
        return this.f32740b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return this.f32742d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final P O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Y yInvoke = this.f32744f.invoke(kotlinTypeRefiner);
        return yInvoke == null ? this : yInvoke;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    /* JADX INFO: renamed from: R0 */
    public final F0 O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Y yInvoke = this.f32744f.invoke(kotlinTypeRefiner);
        return yInvoke == null ? this : yInvoke;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        if (z10 == this.f32742d) {
            return this;
        }
        return z10 ? new X(this) : new W(this);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C3036a0(this, newAttributes);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return this.f32743e;
    }
}
