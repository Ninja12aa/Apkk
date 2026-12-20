package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ad.h;
import p093fe.g;
import p141ie.d;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.M;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f32842e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E f32843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final s0 f32844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f32845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LockBasedStorageManager.k f32846d;

    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Y f32847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final F f32848b;

        public b(@NotNull Y typeParameter, @NotNull F typeAttr) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            this.f32847a = typeParameter;
            this.f32848b = typeAttr;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(bVar.f32847a, this.f32847a) && Intrinsics.a(bVar.f32848b, this.f32848b);
        }

        public final int hashCode() {
            int iHashCode = this.f32847a.hashCode();
            return this.f32848b.hashCode() + (iHashCode * 31) + iHashCode;
        }

        @NotNull
        public final String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f32847a + ", typeAttr=" + this.f32848b + ')';
        }
    }

    public v0(@NotNull E projectionComputer, @NotNull s0 options) {
        Intrinsics.checkNotNullParameter(projectionComputer, "projectionComputer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f32843a = projectionComputer;
        this.f32844b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f32845c = m.b(new t0(this));
        LockBasedStorageManager.k kVarH = lockBasedStorageManager.h(new u0(this));
        Intrinsics.checkNotNullExpressionValue(kVarH, "createMemoizedFunction(...)");
        this.f32846d = kVarH;
    }

    public /* synthetic */ v0(E e10, s0 s0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, (i10 & 2) != 0 ? new s0(false, false) : s0Var);
    }

    public final F0 a(F f10) {
        F0 f0L;
        Y yA = f10.a();
        return (yA == null || (f0L = d.l(yA)) == null) ? (g) this.f32845c.getValue() : f0L;
    }

    @NotNull
    public final P b(@NotNull Y typeParameter, @NotNull F typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Object objInvoke = this.f32846d.invoke(new b(typeParameter, typeAttr));
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (P) objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x028b A[LOOP:0: B:3:0x000f->B:112:0x028b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x028f A[EDGE_INSN: B:117:0x028f->B:113:0x028f BREAK  A[LOOP:0: B:3:0x000f->B:112:0x028b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x015a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0200  */
    /* JADX WARN: Code duplicated, block: B:88:0x020a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0220  */
    public final h c(TypeSubstitutor substitutor, List list, F f10) {
        Y y10;
        boolean z10;
        P type;
        F0 f0D;
        boolean z11;
        P type2;
        boolean z12;
        P type3;
        v0 v0Var = this;
        h hVar = new h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            P p10 = (P) it.next();
            InterfaceC3366d interfaceC3366dQ = p10.M0().q();
            boolean z13 = interfaceC3366dQ instanceof InterfaceC3364b;
            s0 s0Var = v0Var.f32844b;
            if (z13) {
                Set<Y> setC = f10.c();
                boolean z14 = s0Var.f32836a;
                f32842e.getClass();
                Intrinsics.checkNotNullParameter(p10, "<this>");
                Intrinsics.checkNotNullParameter(substitutor, "substitutor");
                F0 f0P0 = p10.P0();
                if (f0P0 instanceof G) {
                    G g10 = (G) f0P0;
                    Y yD = g10.f32697b;
                    if (!yD.M0().getParameters().isEmpty() && yD.M0().q() != null) {
                        List<Y> parameters = yD.M0().getParameters();
                        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                        List<Y> list2 = parameters;
                        ArrayList arrayList = new ArrayList(q.m(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            Y y11 = (Y) it2.next();
                            Iterator it3 = it2;
                            w0 c3047f0 = (w0) CollectionsKt.K(y11.i(), p10.K0());
                            if (!z14 || c3047f0 == null || (type3 = c3047f0.getType()) == null) {
                                if (setC == null && setC.contains(y11)) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (c3047f0 != null || z12) {
                                    c3047f0 = new C3047f0(y11);
                                } else {
                                    z0 z0VarG = substitutor.g();
                                    P type4 = c3047f0.getType();
                                    Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                                    if (z0VarG.e(type4) == null) {
                                        c3047f0 = new C3047f0(y11);
                                    }
                                }
                            } else {
                                Intrinsics.checkNotNullParameter(type3, "<this>");
                                if (D0.c(type3, p141ie.a.f28881a)) {
                                    if (setC == null) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (c3047f0 != null) {
                                        c3047f0 = new C3047f0(y11);
                                    } else {
                                        c3047f0 = new C3047f0(y11);
                                    }
                                }
                            }
                            arrayList.add(c3047f0);
                            it2 = it3;
                        }
                        yD = B0.d(yD, arrayList, null, 2);
                    }
                    Y yD2 = g10.f32698c;
                    if (!yD2.M0().getParameters().isEmpty() && yD2.M0().q() != null) {
                        List<Y> parameters2 = yD2.M0().getParameters();
                        Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                        List<Y> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(q.m(list3, 10));
                        for (Y y12 : list3) {
                            w0 c3047f1 = (w0) CollectionsKt.K(y12.i(), p10.K0());
                            if (!z14 || c3047f1 == null || (type2 = c3047f1.getType()) == null) {
                                if (setC == null && setC.contains(y12)) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (c3047f1 != null || z11) {
                                    c3047f1 = new C3047f0(y12);
                                } else {
                                    z0 z0VarG2 = substitutor.g();
                                    P type5 = c3047f1.getType();
                                    Intrinsics.checkNotNullExpressionValue(type5, "getType(...)");
                                    if (z0VarG2.e(type5) == null) {
                                        c3047f1 = new C3047f0(y12);
                                    }
                                }
                            } else {
                                Intrinsics.checkNotNullParameter(type2, "<this>");
                                if (D0.c(type2, p141ie.a.f28881a)) {
                                    if (setC == null) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    if (c3047f1 != null) {
                                        c3047f1 = new C3047f0(y12);
                                    } else {
                                        c3047f1 = new C3047f0(y12);
                                    }
                                }
                            }
                            arrayList2.add(c3047f1);
                        }
                        yD2 = B0.d(yD2, arrayList2, null, 2);
                    }
                    f0D = T.b(yD, yD2);
                } else {
                    it = it;
                    s0Var = s0Var;
                    if (!(f0P0 instanceof Y)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    y10 = (Y) f0P0;
                    if (!y10.M0().getParameters().isEmpty() && y10.M0().q() != null) {
                        f0D = y10;
                        f0D = y10;
                        List<Y> parameters3 = y10.M0().getParameters();
                        Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                        List<Y> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(q.m(list4, 10));
                        for (Y y13 : list4) {
                            w0 c3047f2 = (w0) CollectionsKt.K(y13.i(), p10.K0());
                            if (!z14 || c3047f2 == null || (type = c3047f2.getType()) == null) {
                                if (setC == null && setC.contains(y13)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (c3047f2 != null || z10) {
                                    c3047f2 = new C3047f0(y13);
                                } else {
                                    z0 z0VarG3 = substitutor.g();
                                    P type6 = c3047f2.getType();
                                    Intrinsics.checkNotNullExpressionValue(type6, "getType(...)");
                                    if (z0VarG3.e(type6) == null) {
                                        c3047f2 = new C3047f0(y13);
                                    }
                                }
                            } else {
                                Intrinsics.checkNotNullParameter(type, "<this>");
                                if (D0.c(type, p141ie.a.f28881a)) {
                                    if (setC == null) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    if (c3047f2 != null) {
                                        c3047f2 = new C3047f0(y13);
                                    } else {
                                        c3047f2 = new C3047f0(y13);
                                    }
                                }
                            }
                            arrayList3.add(c3047f2);
                        }
                        f0D = B0.d(y10, arrayList3, null, 2);
                    }
                }
                f0D = y10;
                f0D = y10;
                f0D = y10;
                P pH = substitutor.h(Variance.OUT_VARIANCE, A.c(f0D, f0P0));
                Intrinsics.checkNotNullExpressionValue(pH, "safeSubstitute(...)");
                hVar.add(pH);
            } else {
                it = it;
                s0Var = s0Var;
                if (interfaceC3366dQ instanceof Y) {
                    Set<Y> setC2 = f10.c();
                    if (setC2 == null || !setC2.contains(interfaceC3366dQ)) {
                        v0Var = this;
                        List<P> upperBounds = ((Y) interfaceC3366dQ).getUpperBounds();
                        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                        hVar.addAll(v0Var.c(substitutor, upperBounds, f10));
                    } else {
                        v0Var = this;
                        hVar.add(v0Var.a(f10));
                    }
                }
                if (!s0Var.f32837b) {
                    break;
                }
                it = it;
            }
            v0Var = this;
            if (!s0Var.f32837b) {
                break;
                break;
            }
            it = it;
        }
        return M.a(hVar);
    }
}
