package Bd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p394yd.AbstractC3374l;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.f0;

/* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class W extends AbstractC0555x implements U {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.n f716E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public final p394yd.X f717F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.j f718G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @NotNull
    public p174kotlin.reflect.jvm.internal.impl.descriptors.b f719H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f715J = {p174kotlin.jvm.internal.J.f31221a.f(new p174kotlin.jvm.internal.B(W.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @NotNull
    public static final a f714I = new a(null);

    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private W(p174kotlin.reflect.jvm.internal.impl.storage.n nVar, p394yd.X x10, p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar, U u10, p409zd.g gVar, CallableMemberDescriptor.Kind kind, p394yd.T t10) {
        super(x10, u10, gVar, p174kotlin.reflect.jvm.internal.impl.name.h.f32408f, kind, t10);
        this.f716E = nVar;
        this.f717F = x10;
        this.f817s = x10.F0();
        nVar.g(new V(this, bVar));
        this.f719H = bVar;
    }

    public /* synthetic */ W(p174kotlin.reflect.jvm.internal.impl.storage.n nVar, p394yd.X x10, p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar, U u10, p409zd.g gVar, CallableMemberDescriptor.Kind kind, p394yd.T t10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, x10, bVar, u10, gVar, kind, t10);
    }

    public static W T0(W w10, p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar) {
        p174kotlin.reflect.jvm.internal.impl.storage.n nVar = w10.f716E;
        p409zd.g annotations = bVar.getAnnotations();
        CallableMemberDescriptor.Kind kindF = bVar.f();
        Intrinsics.checkNotNullExpressionValue(kindF, "getKind(...)");
        p394yd.X x10 = w10.f717F;
        p394yd.T tJ = x10.j();
        Intrinsics.checkNotNullExpressionValue(tJ, "getSource(...)");
        W w11 = new W(nVar, w10.f717F, bVar, w10, annotations, kindF, tJ);
        f714I.getClass();
        TypeSubstitutor typeSubstitutorD = x10.t() == null ? null : TypeSubstitutor.d(x10.W());
        if (typeSubstitutorD == null) {
            return null;
        }
        p394yd.P pF0 = bVar.f0();
        AbstractC0536d abstractC0536dB = pF0 != null ? pF0.b(typeSubstitutorD) : null;
        List<p394yd.P> listR0 = bVar.r0();
        Intrinsics.checkNotNullExpressionValue(listR0, "getContextReceiverParameters(...)");
        List<p394yd.P> list = listR0;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((p394yd.P) it.next()).b(typeSubstitutorD));
        }
        List<p394yd.Y> listV = x10.v();
        List<f0> listH = w10.h();
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = w10.f805g;
        Intrinsics.c(p10);
        w11.N0(null, abstractC0536dB, arrayList, listV, listH, p10, Modality.FINAL, x10.getVisibility());
        return w11;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.c
    public final boolean B() {
        return this.f719H.B();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.c
    @NotNull
    public final InterfaceC3364b C() {
        InterfaceC3364b interfaceC3364bC = this.f719H.C();
        Intrinsics.checkNotNullExpressionValue(interfaceC3364bC, "getConstructedClass(...)");
        return interfaceC3364bC;
    }

    @Override // Bd.AbstractC0555x
    public final AbstractC0555x K0(InterfaceC3369g newOwner, p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, p409zd.g annotations, p174kotlin.reflect.jvm.internal.impl.name.f fVar, CallableMemberDescriptor.Kind kind, p394yd.T source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind != kind2) {
            CallableMemberDescriptor.Kind kind3 = CallableMemberDescriptor.Kind.SYNTHESIZED;
        }
        return new W(this.f716E, this.f717F, this.f719H, this, annotations, kind2, source);
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final U Y(@NotNull InterfaceC3364b newOwner, @NotNull Modality modality, @NotNull AbstractC3374l visibility, @NotNull CallableMemberDescriptor.Kind kind) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        AbstractC0555x.a aVarO0 = O0(TypeSubstitutor.f32732b);
        aVarO0.e(newOwner);
        aVarO0.f827c = modality;
        aVarO0.k(visibility);
        aVarO0.p(kind);
        aVarO0.f837m = false;
        p409zd.a aVarL0 = aVarO0.f848x.L0(aVarO0);
        Intrinsics.d(aVarL0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (U) aVarL0;
    }

    @Override // Bd.AbstractC0555x, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final U G0() {
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarG0 = super.G0();
        Intrinsics.d(eVarG0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (U) eVarG0;
    }

    @Override // Bd.AbstractC0555x, p394yd.V
    @Nullable
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final W b(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        p174kotlin.reflect.jvm.internal.impl.descriptors.e eVarB = super.b(substitutor);
        Intrinsics.d(eVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        W w10 = (W) eVarB;
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = w10.f805g;
        Intrinsics.c(p10);
        TypeSubstitutor typeSubstitutorD = TypeSubstitutor.d(p10);
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorD, "create(...)");
        p174kotlin.reflect.jvm.internal.impl.descriptors.b bVarB = this.f719H.G0().b(typeSubstitutorD);
        if (bVarB == null) {
            return null;
        }
        w10.f719H = bVarB;
        return w10;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e, p394yd.V
    public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.descriptors.c b(TypeSubstitutor typeSubstitutor) {
        throw null;
    }

    @Override // Bd.AbstractC0548p, p394yd.InterfaceC3369g
    public final InterfaceC3367e e() {
        return this.f717F;
    }

    @Override // Bd.AbstractC0548p, p394yd.InterfaceC3369g
    public final InterfaceC3369g e() {
        return this.f717F;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = this.f805g;
        Intrinsics.c(p10);
        return p10;
    }

    @Override // Bd.U
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b p0() {
        return this.f719H;
    }
}
