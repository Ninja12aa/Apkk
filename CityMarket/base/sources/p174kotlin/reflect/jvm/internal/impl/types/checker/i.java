package p174kotlin.reflect.jvm.internal.impl.types.checker;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.b;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p174kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends Y implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CaptureStatus f32758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final n f32759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final F0 f32760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final o0 f32761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f32762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32763g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull CaptureStatus captureStatus, @Nullable F0 f10, @NotNull w0 projection, @NotNull p394yd.Y typeParameter) {
        this(captureStatus, new n(projection, null, null, typeParameter, 6, null), f10, null, false, false, 56, null);
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
    }

    public i(@NotNull CaptureStatus captureStatus, @NotNull n constructor, @Nullable F0 f10, @NotNull o0 attributes, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f32758b = captureStatus;
        this.f32759c = constructor;
        this.f32760d = f10;
        this.f32761e = attributes;
        this.f32762f = z10;
        this.f32763g = z11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(CaptureStatus captureStatus, n nVar, F0 f10, o0 o0Var, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 8) != 0) {
            o0.f32825b.getClass();
            o0Var = o0.f32826c;
        }
        this(captureStatus, nVar, f10, o0Var, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? false : z11);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final o0 L0() {
        return this.f32761e;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final p0 M0() {
        return this.f32759c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return this.f32762f;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 Q0(boolean z10) {
        return new i(this.f32758b, this.f32759c, this.f32760d, this.f32761e, z10, false, 32, null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        return new i(this.f32758b, this.f32759c, this.f32760d, this.f32761e, z10, false, 32, null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new i(this.f32758b, this.f32759c, this.f32760d, newAttributes, this.f32762f, this.f32763g);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final i O0(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        n nVar = this.f32759c;
        nVar.getClass();
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        w0 w0VarB = nVar.f32769a.b(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(w0VarB, "refine(...)");
        m mVar = nVar.f32770b != null ? new m(nVar, kotlinTypeRefiner) : null;
        n nVar2 = nVar.f32771c;
        if (nVar2 == null) {
            nVar2 = nVar;
        }
        n nVar3 = new n(w0VarB, mVar, nVar2, nVar.f32772d);
        F0 f10 = this.f32760d;
        return new i(this.f32758b, nVar3, f10 != null ? kotlinTypeRefiner.a(f10).P0() : null, this.f32761e, this.f32762f, false, 32, null);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        return p093fe.i.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }
}
