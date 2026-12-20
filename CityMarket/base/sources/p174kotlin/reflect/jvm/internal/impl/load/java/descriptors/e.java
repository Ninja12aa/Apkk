package p174kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Bd.N;
import Bd.O;
import Bd.Q;
import Nd.C0930f;
import Nd.o0;
import Td.h;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p174kotlin.reflect.jvm.internal.impl.load.java.F;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.checker.b;
import p174kotlin.reflect.jvm.internal.impl.types.checker.t;
import p378xd.j;
import p378xd.p;
import p378xd.r;
import p394yd.AbstractC3377o;
import p394yd.C3368f;
import p394yd.InterfaceC3369g;
import p394yd.M;
import p394yd.T;
import p394yd.f0;
import p409zd.g;

/* JADX INFO: compiled from: JavaPropertyDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends N implements a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f31666B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @Nullable
    public final Pair<a.InterfaceC0393a<?>, ?> f31667C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull InterfaceC3369g interfaceC3369g, @NotNull g gVar, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, boolean z10, @NotNull f fVar, @NotNull T t10, @Nullable M m10, @NotNull CallableMemberDescriptor.Kind kind, boolean z11, @Nullable Pair<a.InterfaceC0393a<?>, ?> pair) {
        super(interfaceC3369g, m10, gVar, modality, abstractC3377o, z10, fVar, kind, t10, false, false, false, false, false, false);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (modality == null) {
            H(2);
            throw null;
        }
        if (abstractC3377o == null) {
            H(3);
            throw null;
        }
        if (fVar == null) {
            H(4);
            throw null;
        }
        if (t10 == null) {
            H(5);
            throw null;
        }
        if (kind == null) {
            H(6);
            throw null;
        }
        this.f31666B = z11;
        this.f31667C = pair;
    }

    public static /* synthetic */ void H(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = Constants.NAME;
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @NotNull
    public static e R0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull Id.g gVar, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, boolean z10, @NotNull f fVar, @NotNull Ld.a aVar, boolean z11) {
        if (interfaceC3369g == null) {
            H(7);
            throw null;
        }
        if (modality == null) {
            H(9);
            throw null;
        }
        if (fVar == null) {
            H(11);
            throw null;
        }
        if (aVar != null) {
            return new e(interfaceC3369g, gVar, modality, abstractC3377o, z10, fVar, aVar, null, CallableMemberDescriptor.Kind.DECLARATION, z11, null);
        }
        H(12);
        throw null;
    }

    @Override // Bd.N, p394yd.g0
    public final boolean A() {
        P type = getType();
        if (this.f31666B) {
            int i10 = C3368f.f38027a;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(type, "<this>");
            if (((j.H(type) || r.a(type)) && !D0.g(type)) || j.E(type, p.a.f37499g)) {
                C0930f c0930f = o0.f5233a;
                Intrinsics.checkNotNullParameter(type, "<this>");
                t tVar = t.f32781a;
                Intrinsics.checkNotNullParameter(tVar, "<this>");
                Intrinsics.checkNotNullParameter(type, "type");
                c ENHANCED_NULLABILITY_ANNOTATION = F.f31607p;
                Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                tVar.getClass();
                if (!b.a.v(type, ENHANCED_NULLABILITY_ANNOTATION) || j.E(type, p.a.f37499g)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Bd.a0, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean G() {
        return false;
    }

    @Override // Bd.N
    @NotNull
    public final N N0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, @Nullable M m10, @NotNull CallableMemberDescriptor.Kind kind, @NotNull f fVar, @NotNull T.a aVar) {
        if (interfaceC3369g == null) {
            H(13);
            throw null;
        }
        if (modality == null) {
            H(14);
            throw null;
        }
        if (abstractC3377o == null) {
            H(15);
            throw null;
        }
        if (kind == null) {
            H(16);
            throw null;
        }
        if (fVar == null) {
            H(17);
            throw null;
        }
        if (aVar == null) {
            H(18);
            throw null;
        }
        return new e(interfaceC3369g, getAnnotations(), modality, abstractC3377o, this.f742f, fVar, aVar, m10, kind, this.f31666B, this.f31667C);
    }

    @Override // Bd.N
    public final void P0(@NotNull P p10) {
    }

    @Override // Bd.N, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final <V> V i0(a.InterfaceC0393a<V> interfaceC0393a) {
        Pair<a.InterfaceC0393a<?>, ?> pair = this.f31667C;
        if (pair == null || !pair.f31174a.equals(interfaceC0393a)) {
            return null;
        }
        return (V) pair.f31175b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    @NotNull
    public final a n0(@Nullable P p10, @NotNull ArrayList arrayList, @NotNull P p11, @Nullable Pair pair) {
        O o10;
        Q q10;
        Bd.P p12;
        Q qH;
        M mG0 = G0() == this ? null : G0();
        e eVar = new e(e(), getAnnotations(), l(), getVisibility(), this.f742f, getName(), j(), mG0, f(), this.f31666B, pair);
        O o11 = this.f690x;
        if (o11 != null) {
            o10 = o;
            O o12 = new O(eVar, o11.getAnnotations(), o11.l(), o11.getVisibility(), o11.f666e, o11.f667f, o11.f670i, f(), mG0 == null ? null : mG0.c(), o11.j());
            o10.f673l = o11.f673l;
            o10.f704m = p11;
        } else {
            o10 = null;
        }
        Bd.P p13 = this.f691y;
        if (p13 != null) {
            p12 = p;
            Bd.P p14 = new Bd.P(eVar, p13.getAnnotations(), p13.l(), p13.getVisibility(), p13.f666e, p13.f667f, p13.f670i, f(), mG0 == null ? null : mG0.g(), p13.j());
            p12.f673l = p12.f673l;
            f0 f0Var = p13.h().get(0);
            if (f0Var == null) {
                Bd.P.H(6);
                throw null;
            }
            p12.f706m = f0Var;
            q10 = null;
        } else {
            q10 = null;
            p12 = null;
        }
        eVar.O0(o10, p12, this.f692z, this.f674A);
        Function0<p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> function0 = this.f744h;
        if (function0 != null) {
            eVar.K0(this.f743g, function0);
        }
        eVar.x0(q());
        if (p10 == null) {
            qH = q10;
        } else {
            g.f38359k3.getClass();
            qH = h.h(this, p10, g.a.f38361b);
        }
        eVar.Q0(p11, getTypeParameters(), this.f687u, qH, EmptyList.f31207a);
        return eVar;
    }
}
