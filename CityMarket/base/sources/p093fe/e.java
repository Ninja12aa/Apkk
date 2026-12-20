package p093fe;

import Bd.C0552u;
import Bd.N;
import Bd.O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import p394yd.AbstractC3374l;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.M;
import p394yd.P;
import p394yd.T;
import p394yd.Y;
import p394yd.f0;
import p394yd.g0;
import p409zd.g;

/* JADX INFO: compiled from: ErrorPropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f27407a;

    public e() {
        i.f27419a.getClass();
        a aVar = i.f27421c;
        g.f38359k3.getClass();
        N nM0 = N.M0(aVar, g.a.f38361b, Modality.OPEN, C3376n.f38046e, true, f.l(ErrorEntity.ERROR_PROPERTY.getDebugText()), CallableMemberDescriptor.Kind.DECLARATION, T.f38018a);
        g gVar = i.f27423e;
        EmptyList emptyList = EmptyList.f31207a;
        nM0.Q0(gVar, emptyList, null, null, emptyList);
        this.f27407a = nM0;
    }

    @Override // p394yd.g0
    public final boolean A() {
        return this.f27407a.f681o;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return this.f27407a.f683q;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean G() {
        this.f27407a.getClass();
        return false;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return this.f27407a.f682p;
    }

    @Override // p394yd.M
    public final boolean O() {
        return this.f27407a.f685s;
    }

    @Override // p394yd.g0
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> X() {
        return this.f27407a.X();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        N nY = this.f27407a.Y(interfaceC3364b, modality, abstractC3374l, kind);
        Intrinsics.checkNotNullExpressionValue(nY, "copy(...)");
        return nY;
    }

    @Override // p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final M G0() {
        M mG0 = this.f27407a.G0();
        Intrinsics.checkNotNullExpressionValue(mG0, "getOriginal(...)");
        return mG0;
    }

    @Override // p394yd.V
    public final M b(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this.f27407a.b(substitutor);
    }

    @Override // p394yd.V
    public final /* bridge */ /* synthetic */ g0 b(TypeSubstitutor typeSubstitutor) {
        throw null;
    }

    @Override // p394yd.M
    @Nullable
    public final O c() {
        return this.f27407a.f690x;
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        InterfaceC3369g interfaceC3369gE = this.f27407a.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        return interfaceC3369gE;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind f() {
        CallableMemberDescriptor.Kind kindF = this.f27407a.f();
        Intrinsics.checkNotNullExpressionValue(kindF, "getKind(...)");
        return kindF;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final P f0() {
        return this.f27407a.f687u;
    }

    @Override // p394yd.M
    @Nullable
    public final p394yd.O g() {
        return this.f27407a.f691y;
    }

    @Override // p409zd.a
    @NotNull
    public final g getAnnotations() {
        g annotations = this.f27407a.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final f getName() {
        f name = this.f27407a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        return this.f27407a.getReturnType();
    }

    @Override // p394yd.e0
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getType() {
        p174kotlin.reflect.jvm.internal.impl.types.P type = this.f27407a.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<Y> getTypeParameters() {
        List<Y> typeParameters = this.f27407a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        AbstractC3377o visibility = this.f27407a.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f0> h() {
        List<f0> listH = this.f27407a.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        return listH;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final <V> V i0(a.InterfaceC0393a<V> interfaceC0393a) {
        throw null;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return this.f27407a.isExternal();
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final T j() {
        T tJ = this.f27407a.j();
        Intrinsics.checkNotNullExpressionValue(tJ, "getSource(...)");
        return tJ;
    }

    @Override // p394yd.g0
    public final boolean j0() {
        return this.f27407a.f742f;
    }

    @Override // p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modalityL = this.f27407a.l();
        Intrinsics.checkNotNullExpressionValue(modalityL, "getModality(...)");
        return modalityL;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final P l0() {
        return this.f27407a.f688v;
    }

    @Override // p394yd.M
    @Nullable
    public final C0552u m0() {
        return this.f27407a.f674A;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<? extends M> q() {
        Collection<? extends M> collectionQ = this.f27407a.q();
        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
        return collectionQ;
    }

    @Override // p394yd.M
    @Nullable
    public final C0552u q0() {
        return this.f27407a.f692z;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<P> r0() {
        List<P> listR0 = this.f27407a.r0();
        Intrinsics.checkNotNullExpressionValue(listR0, "getContextReceiverParameters(...)");
        return listR0;
    }

    @Override // p394yd.g0
    public final boolean s0() {
        return this.f27407a.f680n;
    }

    @Override // p394yd.M
    @NotNull
    public final ArrayList w() {
        ArrayList arrayListW = this.f27407a.w();
        Intrinsics.checkNotNullExpressionValue(arrayListW, "getAccessors(...)");
        return arrayListW;
    }

    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        N n10 = this.f27407a;
        n10.getClass();
        return (R) interfaceC3371i.b(n10, d10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void x0(@NotNull Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics.checkNotNullParameter(overriddenDescriptors, "overriddenDescriptors");
        this.f27407a.f677k = overriddenDescriptors;
    }
}
