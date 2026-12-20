package Td;

import Nd.C0933i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.jvm.internal.impl.types.C3064w;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p174kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;

/* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements p174kotlin.reflect.jvm.internal.impl.types.checker.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Map<p0, p0> f8226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.e.a f8227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.checker.g f8228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.checker.f f8229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Function2<P, P, Boolean> f8230e;

    /* JADX WARN: Multi-variable type inference failed */
    public u(@Nullable Map<p0, ? extends p0> map, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.e.a equalityAxioms, @NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner, @NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypePreparator, @Nullable Function2<? super P, ? super P, Boolean> function2) {
        Intrinsics.checkNotNullParameter(equalityAxioms, "equalityAxioms");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        this.f8226a = map;
        this.f8227b = equalityAxioms;
        this.f8228c = kotlinTypeRefiner;
        this.f8229d = kotlinTypePreparator;
        this.f8230e = function2;
    }

    @Override // p125he.l
    public final int A(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.T(jVar);
    }

    @Override // p125he.l
    public final boolean B(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(eVar);
    }

    @Override // p125he.l
    @NotNull
    public final p125he.e C(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.b0(this, eVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final Y D(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.c0(fVar, true);
    }

    @Override // p125he.l
    public final Y E(p125he.c cVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.a0(cVar);
    }

    @Override // p125he.l
    @Nullable
    public final p394yd.Y F(@NotNull p125he.p pVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.r(pVar);
    }

    @Override // p125he.l
    public final boolean G(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.F(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final p125he.i H(p125he.h hVar, int i10) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        if (hVar instanceof p125he.g) {
            return kotlin.reflect.jvm.internal.impl.types.checker.b.a.m((p125he.e) hVar, i10);
        }
        if (hVar instanceof p125he.a) {
            p125he.i iVar = ((p125he.a) hVar).get(i10);
            Intrinsics.checkNotNullExpressionValue(iVar, "get(...)");
            return iVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + hVar + ", " + J.f31221a.b(hVar.getClass())).toString());
    }

    @Override // p125he.o
    public final boolean I(@NotNull p125he.f fVar, @NotNull p125he.f fVar2) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.x(fVar, fVar2);
    }

    @Override // p125he.l
    @Nullable
    public final p125he.b J(p125he.f fVar) {
        p125he.g gVarS;
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        C3064w c3064wE = kotlin.reflect.jvm.internal.impl.types.checker.b.a.e(fVar);
        if (c3064wE == null || (gVarS = kotlin.reflect.jvm.internal.impl.types.checker.b.a.S(c3064wE)) == null) {
            gVarS = (p125he.g) fVar;
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.d(this, gVarS);
    }

    @Override // p125he.l
    @NotNull
    public final TypeVariance K(@NotNull p125he.k kVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.u(kVar);
    }

    @Override // p125he.l
    public final int L(p125he.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        if (hVar instanceof p125he.f) {
            return kotlin.reflect.jvm.internal.impl.types.checker.b.a.b((p125he.e) hVar);
        }
        if (hVar instanceof p125he.a) {
            return ((p125he.a) hVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + hVar + ", " + J.f31221a.b(hVar.getClass())).toString());
    }

    @Override // p125he.l
    @Nullable
    public final p125he.b M(@NotNull Y y10) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.d(this, y10);
    }

    @Override // p125he.l
    @NotNull
    public final CaptureStatus N(@NotNull p125he.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.k(bVar);
    }

    @Override // p125he.l
    @NotNull
    public final F0 O(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.R(eVar);
    }

    @Override // p125he.l
    public final boolean P(p125he.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.e(fVar) != null;
    }

    @Override // p125he.l
    public final boolean Q(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.C(eVar);
    }

    @Override // p125he.l
    @Nullable
    public final F0 R(@NotNull p125he.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.Q(bVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @Nullable
    public final Y S(@NotNull P p10) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(p10);
    }

    @Override // p125he.l
    @NotNull
    public final Y T(p125he.e eVar) {
        Y yA0;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        G g10 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(eVar);
        if (g10 != null && (yA0 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.a0(g10)) != null) {
            return yA0;
        }
        Y yH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(eVar);
        Intrinsics.c(yH);
        return yH;
    }

    @Override // p125he.l
    @NotNull
    public final p125he.h U(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.c(fVar);
    }

    @Override // p125he.l
    @NotNull
    public final F0 V(@NotNull ArrayList types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return p174kotlin.reflect.jvm.internal.impl.types.checker.d.a(types);
    }

    @Override // p125he.l
    @Nullable
    public final G W(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(eVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final Y X(@NotNull p125he.c cVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.P(cVar);
    }

    @Override // p125he.l
    @NotNull
    public final y0 Y(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.i(eVar);
    }

    @Override // p125he.l
    public final boolean Z(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(d0(eVar)) != kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(T(eVar));
    }

    @Override // p125he.l
    public final boolean a(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.z(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final Set a0(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.U(this, fVar);
    }

    @Override // p125he.l
    public final boolean b(p125he.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Y yH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(fVar);
        return (yH != null ? J(yH) : null) != null;
    }

    @Override // p125he.l
    public final boolean b0(@NotNull p125he.e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof C0933i;
    }

    @Override // p125he.l
    public final boolean c(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        G g10 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(eVar);
        return (g10 != null ? kotlin.reflect.jvm.internal.impl.types.checker.b.a.f(g10) : null) != null;
    }

    @Override // p125he.l
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.checker.c c0(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.W(this, fVar);
    }

    @Override // p125he.l
    @NotNull
    public final p0 d(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(fVar);
    }

    @Override // p125he.l
    @NotNull
    public final Y d0(p125he.e eVar) {
        Y yP;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        G g10 = kotlin.reflect.jvm.internal.impl.types.checker.b.a.g(eVar);
        if (g10 != null && (yP = kotlin.reflect.jvm.internal.impl.types.checker.b.a.P(g10)) != null) {
            return yP;
        }
        Y yH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(eVar);
        Intrinsics.c(yH);
        return yH;
    }

    @Override // p125he.l
    public final boolean e(@NotNull p125he.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.K(bVar);
    }

    @Override // p125he.l
    @NotNull
    public final TypeVariance e0(@NotNull p125he.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.t(iVar);
    }

    @Override // p125he.l
    public final boolean f(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.A(jVar);
    }

    @Override // p125he.l
    public final boolean f0(@NotNull p125he.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.M(iVar);
    }

    @Override // p125he.l
    public final Y g(p125he.f fVar, CaptureStatus captureStatus) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.j(fVar, captureStatus);
    }

    @Override // p125he.l
    @Nullable
    public final F0 g0(@NotNull p125he.i iVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.q(this, iVar);
    }

    @Override // p125he.l
    @NotNull
    public final p125he.k h(@NotNull p125he.j jVar, int i10) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.o(jVar, i10);
    }

    @Override // p125he.l
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.checker.n h0(@NotNull p125he.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.Z(bVar);
    }

    @Override // p125he.l
    public final int i(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.b(eVar);
    }

    @Override // p125he.l
    public final boolean i0(p125he.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.H(r(fVar)) && !kotlin.reflect.jvm.internal.impl.types.checker.b.a.I(fVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final F0 j(@NotNull p125he.g gVar, @NotNull p125he.g gVar2) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.l(this, gVar, gVar2);
    }

    @Override // p125he.l
    public final boolean j0(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.N(fVar);
    }

    @Override // p125he.l
    @Nullable
    public final void k(p125he.f fVar, p125he.j constructor) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final Y k0(@NotNull p125he.c cVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.a0(cVar);
    }

    @Override // p125he.l
    public final boolean l(p125he.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(fVar));
    }

    @Override // p125he.l
    @NotNull
    public final List<p125he.i> l0(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.n(eVar);
    }

    @Override // p125he.l
    public final boolean m(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.y(jVar);
    }

    @Override // p125he.l
    public final boolean m0(@NotNull p125he.j c10, @NotNull p125he.j c11) {
        Intrinsics.checkNotNullParameter(c10, "c1");
        Intrinsics.checkNotNullParameter(c11, "c2");
        if (!(c10 instanceof p0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c11 instanceof p0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.a(c10, c11)) {
            p0 p0Var = (p0) c10;
            p0 p0Var2 = (p0) c11;
            if (!this.f8227b.a(p0Var, p0Var2)) {
                Map<p0, p0> map = this.f8226a;
                if (map != null) {
                    p0 p0Var3 = map.get(p0Var);
                    p0 p0Var4 = map.get(p0Var2);
                    if ((p0Var3 == null || !p0Var3.equals(p0Var2)) && (p0Var4 == null || !p0Var4.equals(p0Var))) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // p125he.l
    public final Y n(p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(eVar);
    }

    @Override // p125he.l
    public final boolean n0(@NotNull p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.O(fVar);
    }

    @Override // p125he.l
    public final boolean o(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.B(jVar);
    }

    @Override // p125he.l
    public final boolean o0(p125he.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.z(kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(fVar));
    }

    @Override // p125he.l
    @Nullable
    public final p125he.i p(p125he.f fVar, int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (i10 < 0 || i10 >= kotlin.reflect.jvm.internal.impl.types.checker.b.a.b(fVar)) {
            return null;
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.m(fVar, i10);
    }

    @Override // p125he.l
    public final boolean p0(@NotNull p125he.e eVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.L(eVar);
    }

    @Override // p125he.l
    public final boolean q(@NotNull p125he.k kVar, @Nullable p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.w(kVar, jVar);
    }

    @Override // p125he.l
    public final boolean q0(@NotNull p125he.b receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof Ud.a;
    }

    @Override // p125he.l
    @NotNull
    public final p0 r(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Y yH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(eVar);
        if (yH == null) {
            yH = d0(eVar);
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(yH);
    }

    @Override // p125he.l
    public final Y r0(p125he.f fVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.c0(fVar, false);
    }

    @Override // p125he.l
    public final boolean s(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.H(jVar);
    }

    @Override // p125he.l
    public final boolean s0(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Y yH = kotlin.reflect.jvm.internal.impl.types.checker.b.a.h(eVar);
        return (yH != null ? kotlin.reflect.jvm.internal.impl.types.checker.b.a.e(yH) : null) != null;
    }

    @Override // p125he.l
    public final boolean t(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final p125he.i u(@NotNull p125he.e eVar, int i10) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.m(eVar, i10);
    }

    @Override // p125he.l
    @NotNull
    public final Collection<p125he.e> v(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.X(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final w0 w(@NotNull Ud.b bVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.V(bVar);
    }

    @Override // p125he.l
    public final boolean x(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return !Intrinsics.a(kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(d0(eVar)), kotlin.reflect.jvm.internal.impl.types.checker.b.a.Y(T(eVar)));
    }

    @Override // p125he.l
    @NotNull
    public final List<p125he.k> y(@NotNull p125he.j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.p(jVar);
    }

    @Override // p125he.l
    public final Y z(p125he.c cVar) {
        return kotlin.reflect.jvm.internal.impl.types.checker.b.a.P(cVar);
    }
}
