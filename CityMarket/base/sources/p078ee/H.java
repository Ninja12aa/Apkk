package p078ee;

import Bd.AbstractC0540h;
import Bd.C0539g;
import Qd.c;
import Qd.g;
import Qd.h;
import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.i;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3370h;
import p394yd.T;
import p394yd.c0;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H extends AbstractC0540h implements v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final i f27028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final c f27029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final g f27030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final h f27031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final u f27032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Y f27033o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Y f27034p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<? extends p394yd.Y> f27035q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Y f27036r;

    /* JADX WARN: Illegal instructions before constructor call */
    public H(@NotNull n storageManager, @NotNull InterfaceC3369g containingDeclaration, @NotNull p409zd.g annotations, @NotNull f name, @NotNull AbstractC3377o visibility, @NotNull i proto, @NotNull c nameResolver, @NotNull g typeTable, @NotNull h versionRequirementTable, @Nullable u uVar) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        T.a NO_SOURCE = T.f38018a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f27028j = proto;
        this.f27029k = nameResolver;
        this.f27030l = typeTable;
        this.f27031m = versionRequirementTable;
        this.f27032n = uVar;
    }

    @Override // p078ee.v
    public final p E() {
        return this.f27028j;
    }

    @Override // Bd.AbstractC0540h
    @NotNull
    public final List<p394yd.Y> G0() {
        List list = this.f27035q;
        if (list != null) {
            return list;
        }
        Intrinsics.l("typeConstructorParameters");
        throw null;
    }

    public final void K0(@NotNull List<? extends p394yd.Y> declaredTypeParameters, @NotNull Y underlyingType, @NotNull Y expandedType) {
        l lVarE0;
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        Intrinsics.checkNotNullParameter(expandedType, "expandedType");
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        this.f751g = declaredTypeParameters;
        this.f27033o = underlyingType;
        this.f27034p = expandedType;
        this.f27035q = c0.b(this);
        InterfaceC3364b interfaceC3364bT = t();
        if (interfaceC3364bT == null || (lVarE0 = interfaceC3364bT.E0()) == null) {
            lVarE0 = l.b.f10414b;
        }
        C0539g c0539g = new C0539g(this);
        p093fe.g gVar = D0.f32689a;
        Y yC = p093fe.i.f(this) ? p093fe.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, toString()) : D0.n(k(), lVarE0, c0539g);
        Intrinsics.checkNotNullExpressionValue(yC, "makeUnsubstitutedType(...)");
        this.f27036r = yC;
    }

    @Override // p078ee.v
    @NotNull
    public final g T() {
        return this.f27030l;
    }

    @Override // p394yd.X
    @NotNull
    public final Y W() {
        Y y10 = this.f27034p;
        if (y10 != null) {
            return y10;
        }
        Intrinsics.l("expandedType");
        throw null;
    }

    @Override // p078ee.v
    @NotNull
    public final c a0() {
        return this.f27029k;
    }

    @Override // p394yd.V
    public final InterfaceC3370h b(TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.f32733a.f()) {
            return this;
        }
        InterfaceC3369g interfaceC3369gE = e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        p409zd.g annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        f name = getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        H h10 = new H(this.f749e, interfaceC3369gE, annotations, name, this.f750f, this.f27028j, this.f27029k, this.f27030l, this.f27031m, this.f27032n);
        List<p394yd.Y> listV = v();
        Y yG0 = g0();
        Variance variance = Variance.INVARIANT;
        P pH = substitutor.h(variance, yG0);
        Intrinsics.checkNotNullExpressionValue(pH, "safeSubstitute(...)");
        Y yA = B0.a(pH);
        P pH2 = substitutor.h(variance, W());
        Intrinsics.checkNotNullExpressionValue(pH2, "safeSubstitute(...)");
        h10.K0(listV, yA, B0.a(pH2));
        return h10;
    }

    @Override // p078ee.v
    @Nullable
    public final u d0() {
        return this.f27032n;
    }

    @Override // p394yd.X
    @NotNull
    public final Y g0() {
        Y y10 = this.f27033o;
        if (y10 != null) {
            return y10;
        }
        Intrinsics.l("underlyingType");
        throw null;
    }

    @Override // p394yd.X
    @Nullable
    public final InterfaceC3364b t() {
        if (A.d(W())) {
            return null;
        }
        InterfaceC3366d interfaceC3366dQ = W().M0().q();
        if (interfaceC3366dQ instanceof InterfaceC3364b) {
            return (InterfaceC3364b) interfaceC3366dQ;
        }
        return null;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final Y u() {
        Y y10 = this.f27036r;
        if (y10 != null) {
            return y10;
        }
        Intrinsics.l("defaultTypeImpl");
        throw null;
    }
}
