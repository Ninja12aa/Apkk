package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.C3060s;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.AbstractC3377o;
import p394yd.C3386y;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3370h;
import p394yd.InterfaceC3371i;
import p394yd.d0;

/* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class D extends E {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f629h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TypeSubstitutor f631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypeSubstitutor f632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3060s f635g;

    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    public class a implements Function1<p394yd.Y, Boolean> {
        public a(D d10) {
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Boolean invoke(p394yd.Y y10) {
            return Boolean.valueOf(!y10.o0());
        }
    }

    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    public class b implements Function1<p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.Y> {
        public b() {
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final p174kotlin.reflect.jvm.internal.impl.types.Y invoke(p174kotlin.reflect.jvm.internal.impl.types.Y y10) {
            p174kotlin.reflect.jvm.internal.impl.types.Y y11 = y10;
            D d10 = D.this;
            if (y11 != null) {
                return d10.f631c.f32733a.f() ? y11 : (p174kotlin.reflect.jvm.internal.impl.types.Y) d10.G0().j(Variance.INVARIANT, y11);
            }
            int i10 = D.f629h;
            d10.getClass();
            return y11;
        }
    }

    public D(E e10, TypeSubstitutor typeSubstitutor) {
        this.f630b = e10;
        this.f631c = typeSubstitutor;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    public static /* synthetic */ void A0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean D() {
        return this.f630b.D();
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l E0() {
        return K(Wd.e.i(Td.i.d(this.f630b)));
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return this.f630b.F0();
    }

    public final TypeSubstitutor G0() {
        if (this.f632d == null) {
            TypeSubstitutor typeSubstitutor = this.f631c;
            if (typeSubstitutor.f32733a.f()) {
                this.f632d = typeSubstitutor;
            } else {
                List<p394yd.Y> parameters = this.f630b.k().getParameters();
                this.f633e = new ArrayList(parameters.size());
                this.f632d = p174kotlin.reflect.jvm.internal.impl.types.A.e(parameters, typeSubstitutor.g(), this, this.f633e);
                this.f634f = CollectionsKt.F(this.f633e, new a(this));
            }
        }
        return this.f632d;
    }

    @Override // Bd.E
    @NotNull
    public final Zd.l H(@NotNull z0 z0Var, @NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            A0(6);
            throw null;
        }
        Zd.l lVarH = this.f630b.H(z0Var, gVar);
        if (!this.f631c.f32733a.f()) {
            return new Zd.u(lVarH, G0());
        }
        if (lVarH != null) {
            return lVarH;
        }
        A0(7);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final List<p394yd.P> H0() {
        List<p394yd.P> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        A0(17);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean I0() {
        return this.f630b.I0();
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<InterfaceC3364b> J() {
        Collection<InterfaceC3364b> collectionJ = this.f630b.J();
        if (collectionJ != null) {
            return collectionJ;
        }
        A0(31);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final p394yd.P J0() {
        throw new UnsupportedOperationException();
    }

    @Override // Bd.E
    @NotNull
    public final Zd.l K(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            A0(13);
            throw null;
        }
        Zd.l lVarK = this.f630b.K(gVar);
        if (!this.f631c.f32733a.f()) {
            return new Zd.u(lVarK, G0());
        }
        if (lVarK != null) {
            return lVarK;
        }
        A0(14);
        throw null;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return this.f630b.L();
    }

    @Override // p394yd.InterfaceC3367e
    public final boolean M() {
        return this.f630b.M();
    }

    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b R() {
        return this.f630b.R();
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l S() {
        Zd.l lVarS = this.f630b.S();
        if (lVarS != null) {
            return lVarS;
        }
        A0(15);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final InterfaceC3364b V() {
        return this.f630b.V();
    }

    @Override // Bd.E, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3364b G0() {
        InterfaceC3364b interfaceC3364bG0 = this.f630b.G0();
        if (interfaceC3364bG0 != null) {
            return interfaceC3364bG0;
        }
        A0(21);
        throw null;
    }

    @Override // p394yd.V
    @NotNull
    public final InterfaceC3370h b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return typeSubstitutor.f32733a.f() ? this : new D(this, TypeSubstitutor.f(typeSubstitutor.g(), G0().g()));
        }
        A0(23);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l b0(@NotNull z0 z0Var) {
        return H(z0Var, Wd.e.i(Td.i.d(this)));
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        InterfaceC3369g interfaceC3369gE = this.f630b.e();
        if (interfaceC3369gE != null) {
            return interfaceC3369gE;
        }
        A0(22);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final ClassKind f() {
        ClassKind classKindF = this.f630b.f();
        if (classKindF != null) {
            return classKindF;
        }
        A0(25);
        throw null;
    }

    @Override // p409zd.a
    @NotNull
    public final p409zd.g getAnnotations() {
        p409zd.g annotations = this.f630b.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        A0(19);
        throw null;
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        p174kotlin.reflect.jvm.internal.impl.name.f name = this.f630b.getName();
        if (name != null) {
            return name;
        }
        A0(20);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v, p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        AbstractC3377o visibility = this.f630b.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        A0(27);
        throw null;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return this.f630b.isExternal();
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean isInline() {
        return this.f630b.isInline();
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final p394yd.T j() {
        yd.T.a aVar = p394yd.T.f38018a;
        if (aVar != null) {
            return aVar;
        }
        A0(29);
        throw null;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        p0 p0VarK = this.f630b.k();
        if (this.f631c.f32733a.f()) {
            if (p0VarK != null) {
                return p0VarK;
            }
            A0(0);
            throw null;
        }
        if (this.f635g == null) {
            TypeSubstitutor typeSubstitutorG0 = G0();
            Collection<p174kotlin.reflect.jvm.internal.impl.types.P> collectionN = p0VarK.n();
            ArrayList arrayList = new ArrayList(collectionN.size());
            Iterator<p174kotlin.reflect.jvm.internal.impl.types.P> it = collectionN.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorG0.j(Variance.INVARIANT, it.next()));
            }
            this.f635g = new C3060s(this, this.f633e, arrayList, LockBasedStorageManager.f32657e);
        }
        C3060s c3060s = this.f635g;
        if (c3060s != null) {
            return c3060s;
        }
        A0(1);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modalityL = this.f630b.l();
        if (modalityL != null) {
            return modalityL;
        }
        A0(26);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> m() {
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> collectionM = this.f630b.m();
        ArrayList arrayList = new ArrayList(collectionM.size());
        for (p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar : collectionM) {
            arrayList.add(((p174kotlin.reflect.jvm.internal.impl.descriptors.b) bVar.D0().d(bVar.G0()).g(bVar.l()).k(bVar.getVisibility()).p(bVar.f()).m().b()).b(G0()));
        }
        return arrayList;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean n() {
        return this.f630b.n();
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3366d
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.Y u() {
        return p174kotlin.reflect.jvm.internal.impl.types.T.g(k(), D0.e(k().getParameters()), C3063v.f32841a.a(getAnnotations()), false, E0());
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3367e
    @NotNull
    public final List<p394yd.Y> v() {
        G0();
        ArrayList arrayList = this.f634f;
        if (arrayList != null) {
            return arrayList;
        }
        A0(30);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) ((kotlin.reflect.jvm.internal.impl.renderer.t.a) interfaceC3371i).f(this, (StringBuilder) d10);
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l y0() {
        Zd.l lVarY0 = this.f630b.y0();
        if (lVarY0 != null) {
            return lVarY0;
        }
        A0(28);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    public final boolean z() {
        return this.f630b.z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3364b
    @Nullable
    public final d0<p174kotlin.reflect.jvm.internal.impl.types.Y> z0() {
        d0<p174kotlin.reflect.jvm.internal.impl.types.Y> d0VarZ0 = this.f630b.z0();
        if (d0VarZ0 == null) {
            return null;
        }
        b transform = new b();
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (d0VarZ0 instanceof p394yd.r) {
            p394yd.r rVar = (p394yd.r) d0VarZ0;
            return new p394yd.r(rVar.f38060a, (p125he.f) transform.invoke(rVar.f38061b));
        }
        if (!(d0VarZ0 instanceof C3386y)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable<Pair> iterable = ((C3386y) d0VarZ0).f38064a;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(iterable, 10));
        for (Pair pair : iterable) {
            arrayList.add(new Pair((p174kotlin.reflect.jvm.internal.impl.name.f) pair.f31174a, transform.invoke((p125he.f) pair.f31175b)));
        }
        return new C3386y(arrayList);
    }
}
