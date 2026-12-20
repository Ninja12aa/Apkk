package p394yd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p409zd.g;

/* JADX INFO: renamed from: yd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3363a implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Y f38022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3369g f38023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38024c;

    public C3363a(@NotNull Y originalDescriptor, @NotNull InterfaceC3369g declarationDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(originalDescriptor, "originalDescriptor");
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        this.f38022a = originalDescriptor;
        this.f38023b = declarationDescriptor;
        this.f38024c = i10;
    }

    @Override // p394yd.Y
    public final boolean F() {
        return this.f38022a.F();
    }

    @Override // p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Y G0() {
        Y yG0 = this.f38022a.G0();
        Intrinsics.checkNotNullExpressionValue(yG0, "getOriginal(...)");
        return yG0;
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        return this.f38023b;
    }

    @Override // p409zd.a
    @NotNull
    public final g getAnnotations() {
        return this.f38022a.getAnnotations();
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final f getName() {
        f name = this.f38022a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p394yd.Y
    @NotNull
    public final List<P> getUpperBounds() {
        List<P> upperBounds = this.f38022a.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p394yd.Y
    @NotNull
    public final n h0() {
        n nVarH0 = this.f38022a.h0();
        Intrinsics.checkNotNullExpressionValue(nVarH0, "getStorageManager(...)");
        return nVarH0;
    }

    @Override // p394yd.Y
    public final int i() {
        return this.f38022a.i() + this.f38024c;
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final T j() {
        T tJ = this.f38022a.j();
        Intrinsics.checkNotNullExpressionValue(tJ, "getSource(...)");
        return tJ;
    }

    @Override // p394yd.Y, p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        p0 p0VarK = this.f38022a.k();
        Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
        return p0VarK;
    }

    @Override // p394yd.Y
    @NotNull
    public final Variance o() {
        Variance varianceO = this.f38022a.o();
        Intrinsics.checkNotNullExpressionValue(varianceO, "getVariance(...)");
        return varianceO;
    }

    @Override // p394yd.Y
    public final boolean o0() {
        return true;
    }

    @NotNull
    public final String toString() {
        return this.f38022a + "[inner-copy]";
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final Y u() {
        Y yU = this.f38022a.u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        return yU;
    }

    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) this.f38022a.x(interfaceC3371i, d10);
    }
}
