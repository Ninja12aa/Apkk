package Ud;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Y implements p125he.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final w0 f8398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f8399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final o0 f8401e;

    public a(@NotNull w0 typeProjection, @NotNull b constructor, boolean z10, @NotNull o0 attributes) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f8398b = typeProjection;
        this.f8399c = constructor;
        this.f8400d = z10;
        this.f8401e = attributes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(w0 w0Var, b bVar, boolean z10, o0 o0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        bVar = (i10 & 2) != 0 ? new c(w0Var) : bVar;
        z10 = (i10 & 4) != 0 ? false : z10;
        if ((i10 & 8) != 0) {
            o0.f32825b.getClass();
            o0Var = o0.f32826c;
        }
        this(w0Var, bVar, z10, o0Var);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        return this.f8401e;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final p0 M0() {
        return this.f8399c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return this.f8400d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final P O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        w0 w0VarB = this.f8398b.b(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(w0VarB, "refine(...)");
        return new a(w0VarB, this.f8399c, this.f8400d, this.f8401e);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 Q0(boolean z10) {
        if (z10 == this.f8400d) {
            return this;
        }
        return new a(this.f8398b, this.f8399c, z10, this.f8401e);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    /* JADX INFO: renamed from: R0 */
    public final F0 O0(g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        w0 w0VarB = this.f8398b.b(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(w0VarB, "refine(...)");
        return new a(w0VarB, this.f8399c, this.f8400d, this.f8401e);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        if (z10 == this.f8400d) {
            return this;
        }
        return new a(this.f8398b, this.f8399c, z10, this.f8401e);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new a(this.f8398b, this.f8399c, this.f8400d, newAttributes);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return i.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f8398b);
        sb2.append(')');
        sb2.append(this.f8400d ? "?" : "");
        return sb2.toString();
    }
}
