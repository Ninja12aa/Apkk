package p174kotlin.reflect.jvm.internal.impl.types.checker;

import Nd.C0933i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.a;
import p125he.b;
import p125he.c;
import p125he.e;
import p125he.f;
import p125he.g;
import p125he.h;
import p125he.i;
import p125he.j;
import p125he.k;
import p125he.p;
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

/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t f32781a = new t();

    private t() {
    }

    @Override // p125he.l
    public final int A(@NotNull j jVar) {
        return b.a.T(jVar);
    }

    @Override // p125he.l
    public final boolean B(@NotNull e eVar) {
        return b.a.G(eVar);
    }

    @Override // p125he.l
    @NotNull
    public final e C(@NotNull e eVar) {
        return b.a.b0(this, eVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final Y D(@NotNull f fVar) {
        return b.a.c0(fVar, true);
    }

    @Override // p125he.l
    public final Y E(c cVar) {
        return b.a.a0(cVar);
    }

    @Override // p125he.l
    @Nullable
    public final p394yd.Y F(@NotNull p pVar) {
        return b.a.r(pVar);
    }

    @Override // p125he.l
    public final boolean G(@NotNull j jVar) {
        return b.a.F(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final i H(h hVar, int i10) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        if (hVar instanceof g) {
            return b.a.m((e) hVar, i10);
        }
        if (hVar instanceof a) {
            i iVar = ((a) hVar).get(i10);
            Intrinsics.checkNotNullExpressionValue(iVar, "get(...)");
            return iVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + hVar + ", " + J.f31221a.b(hVar.getClass())).toString());
    }

    @Override // p125he.o
    public final boolean I(@NotNull f fVar, @NotNull f fVar2) {
        return b.a.x(fVar, fVar2);
    }

    @Override // p125he.l
    @Nullable
    public final b J(f fVar) {
        g gVarS;
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        C3064w c3064wE = b.a.e(fVar);
        if (c3064wE == null || (gVarS = b.a.S(c3064wE)) == null) {
            gVarS = (g) fVar;
        }
        return b.a.d(this, gVarS);
    }

    @Override // p125he.l
    @NotNull
    public final TypeVariance K(@NotNull k kVar) {
        return b.a.u(kVar);
    }

    @Override // p125he.l
    public final int L(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        if (hVar instanceof f) {
            return b.a.b((e) hVar);
        }
        if (hVar instanceof a) {
            return ((a) hVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + hVar + ", " + J.f31221a.b(hVar.getClass())).toString());
    }

    @Override // p125he.l
    @Nullable
    public final b M(@NotNull Y y10) {
        return b.a.d(this, y10);
    }

    @Override // p125he.l
    @NotNull
    public final CaptureStatus N(@NotNull b bVar) {
        return b.a.k(bVar);
    }

    @Override // p125he.l
    @NotNull
    public final F0 O(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return b.a.R(eVar);
    }

    @Override // p125he.l
    public final boolean P(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return b.a.e(fVar) != null;
    }

    @Override // p125he.l
    public final boolean Q(@NotNull e eVar) {
        return b.a.C(eVar);
    }

    @Override // p125he.l
    @Nullable
    public final F0 R(@NotNull b bVar) {
        return b.a.Q(bVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @Nullable
    public final Y S(@NotNull P p10) {
        return b.a.h(p10);
    }

    @Override // p125he.l
    @NotNull
    public final Y T(e eVar) {
        Y yA0;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        G g10 = b.a.g(eVar);
        if (g10 != null && (yA0 = b.a.a0(g10)) != null) {
            return yA0;
        }
        Y yH = b.a.h(eVar);
        Intrinsics.c(yH);
        return yH;
    }

    @Override // p125he.l
    @NotNull
    public final h U(@NotNull f fVar) {
        return b.a.c(fVar);
    }

    @Override // p125he.l
    @NotNull
    public final F0 V(@NotNull ArrayList types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return d.a(types);
    }

    @Override // p125he.l
    @Nullable
    public final G W(@NotNull e eVar) {
        return b.a.g(eVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final Y X(@NotNull c cVar) {
        return b.a.P(cVar);
    }

    @Override // p125he.l
    @NotNull
    public final y0 Y(@NotNull e eVar) {
        return b.a.i(eVar);
    }

    @Override // p125he.l
    public final boolean Z(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return b.a.G(d0(eVar)) != b.a.G(T(eVar));
    }

    @Override // p125he.l
    public final boolean a(@NotNull j jVar) {
        return b.a.z(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final Set a0(@NotNull f fVar) {
        return b.a.U(this, fVar);
    }

    @Override // p125he.l
    public final boolean b(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Y yH = b.a.h(fVar);
        return (yH != null ? J(yH) : null) != null;
    }

    @Override // p125he.l
    public final boolean b0(@NotNull e receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof C0933i;
    }

    @Override // p125he.l
    public final boolean c(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        G g10 = b.a.g(eVar);
        return (g10 != null ? b.a.f(g10) : null) != null;
    }

    @Override // p125he.l
    @NotNull
    public final c c0(@NotNull f fVar) {
        return b.a.W(this, fVar);
    }

    @Override // p125he.l
    @NotNull
    public final p0 d(@NotNull f fVar) {
        return b.a.Y(fVar);
    }

    @Override // p125he.l
    @NotNull
    public final Y d0(e eVar) {
        Y yP;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        G g10 = b.a.g(eVar);
        if (g10 != null && (yP = b.a.P(g10)) != null) {
            return yP;
        }
        Y yH = b.a.h(eVar);
        Intrinsics.c(yH);
        return yH;
    }

    @Override // p125he.l
    public final boolean e(@NotNull b bVar) {
        return b.a.K(bVar);
    }

    @Override // p125he.l
    @NotNull
    public final TypeVariance e0(@NotNull i iVar) {
        return b.a.t(iVar);
    }

    @Override // p125he.l
    public final boolean f(@NotNull j jVar) {
        return b.a.A(jVar);
    }

    @Override // p125he.l
    public final boolean f0(@NotNull i iVar) {
        return b.a.M(iVar);
    }

    @Override // p125he.l
    public final Y g(f fVar, CaptureStatus captureStatus) {
        return b.a.j(fVar, captureStatus);
    }

    @Override // p125he.l
    @Nullable
    public final F0 g0(@NotNull i iVar) {
        return b.a.q(this, iVar);
    }

    @Override // p125he.l
    @NotNull
    public final k h(@NotNull j jVar, int i10) {
        return b.a.o(jVar, i10);
    }

    @Override // p125he.l
    @NotNull
    public final n h0(@NotNull b bVar) {
        return b.a.Z(bVar);
    }

    @Override // p125he.l
    public final int i(@NotNull e eVar) {
        return b.a.b(eVar);
    }

    @Override // p125he.l
    public final boolean i0(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return b.a.H(r(fVar)) && !b.a.I(fVar);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final F0 j(@NotNull g gVar, @NotNull g gVar2) {
        return b.a.l(this, gVar, gVar2);
    }

    @Override // p125he.l
    public final boolean j0(@NotNull f fVar) {
        return b.a.N(fVar);
    }

    @Override // p125he.l
    @Nullable
    public final void k(f fVar, j constructor) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.b
    @NotNull
    public final Y k0(@NotNull c cVar) {
        return b.a.a0(cVar);
    }

    @Override // p125he.l
    public final boolean l(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return b.a.E(b.a.Y(fVar));
    }

    @Override // p125he.l
    @NotNull
    public final List<i> l0(@NotNull e eVar) {
        return b.a.n(eVar);
    }

    @Override // p125he.l
    public final boolean m(@NotNull j jVar) {
        return b.a.y(jVar);
    }

    @Override // p125he.l
    public final boolean m0(@NotNull j jVar, @NotNull j jVar2) {
        return b.a.a(jVar, jVar2);
    }

    @Override // p125he.l
    public final Y n(e eVar) {
        return b.a.h(eVar);
    }

    @Override // p125he.l
    public final boolean n0(@NotNull f fVar) {
        return b.a.O(fVar);
    }

    @Override // p125he.l
    public final boolean o(@NotNull j jVar) {
        return b.a.B(jVar);
    }

    @Override // p125he.l
    public final boolean o0(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return b.a.z(b.a.Y(fVar));
    }

    @Override // p125he.l
    @Nullable
    public final i p(f fVar, int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (i10 < 0 || i10 >= b.a.b(fVar)) {
            return null;
        }
        return b.a.m(fVar, i10);
    }

    @Override // p125he.l
    public final boolean p0(@NotNull e eVar) {
        return b.a.L(eVar);
    }

    @Override // p125he.l
    public final boolean q(@NotNull k kVar, @Nullable j jVar) {
        return b.a.w(kVar, jVar);
    }

    @Override // p125he.l
    public final boolean q0(@NotNull b receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return receiver instanceof Ud.a;
    }

    @Override // p125he.l
    @NotNull
    public final p0 r(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Y yH = b.a.h(eVar);
        if (yH == null) {
            yH = d0(eVar);
        }
        return b.a.Y(yH);
    }

    @Override // p125he.l
    public final Y r0(f fVar) {
        return b.a.c0(fVar, false);
    }

    @Override // p125he.l
    public final boolean s(@NotNull j jVar) {
        return b.a.H(jVar);
    }

    @Override // p125he.l
    public final boolean s0(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Y yH = b.a.h(eVar);
        return (yH != null ? b.a.e(yH) : null) != null;
    }

    @Override // p125he.l
    public final boolean t(@NotNull j jVar) {
        return b.a.E(jVar);
    }

    @NotNull
    public final e t0(e eVar) {
        Y yC0;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Y yH = b.a.h(eVar);
        return (yH == null || (yC0 = b.a.c0(yH, true)) == null) ? eVar : yC0;
    }

    @Override // p125he.l
    @NotNull
    public final i u(@NotNull e eVar, int i10) {
        return b.a.m(eVar, i10);
    }

    @Override // p125he.l
    @NotNull
    public final Collection<e> v(@NotNull j jVar) {
        return b.a.X(jVar);
    }

    @Override // p125he.l
    @NotNull
    public final w0 w(@NotNull Ud.b bVar) {
        return b.a.V(bVar);
    }

    @Override // p125he.l
    public final boolean x(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return !Intrinsics.a(b.a.Y(d0(eVar)), b.a.Y(T(eVar)));
    }

    @Override // p125he.l
    @NotNull
    public final List<k> y(@NotNull j jVar) {
        return b.a.p(jVar);
    }

    @Override // p125he.l
    public final Y z(c cVar) {
        return b.a.P(cVar);
    }
}
