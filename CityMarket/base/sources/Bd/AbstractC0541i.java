package Bd;

import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.InterfaceC3372j;

/* JADX INFO: renamed from: Bd.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0541i extends AbstractC0548p implements p394yd.Y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Variance f754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<p0> f757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<p174kotlin.reflect.jvm.internal.impl.types.Y> f758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.n f759j;

    /* JADX INFO: renamed from: Bd.i$a */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class a implements Function0<p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.reflect.jvm.internal.impl.storage.n f760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p394yd.W f761b;

        public a(p174kotlin.reflect.jvm.internal.impl.storage.n nVar, p394yd.W w10) {
            this.f760a = nVar;
            this.f761b = w10;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p0 invoke() {
            return new c(AbstractC0541i.this, this.f760a, this.f761b);
        }
    }

    /* JADX INFO: renamed from: Bd.i$b */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class b implements Function0<p174kotlin.reflect.jvm.internal.impl.types.Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.reflect.jvm.internal.impl.name.f f763a;

        public b(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
            this.f763a = fVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p174kotlin.reflect.jvm.internal.impl.types.Y invoke() {
            o0.f32825b.getClass();
            return p174kotlin.reflect.jvm.internal.impl.types.T.g(AbstractC0541i.this.k(), Collections.emptyList(), o0.f32826c, false, new Zd.j(new C0542j(this)));
        }
    }

    /* JADX INFO: renamed from: Bd.i$c */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    public class c extends AbstractC3056n {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p394yd.W f765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AbstractC0541i f766d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull AbstractC0541i abstractC0541i, p174kotlin.reflect.jvm.internal.impl.storage.n nVar, p394yd.W w10) {
            super(nVar);
            if (nVar == null) {
                j(0);
                throw null;
            }
            this.f766d = abstractC0541i;
            this.f765c = w10;
        }

        public static /* synthetic */ void j(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = S0.f24292a;
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3061t
        public final boolean b(@NotNull InterfaceC3366d interfaceC3366d) {
            if (interfaceC3366d instanceof p394yd.Y) {
                p174kotlin.reflect.jvm.internal.impl.resolve.a aVar = p174kotlin.reflect.jvm.internal.impl.resolve.a.f32631a;
                p394yd.Y b10 = (p394yd.Y) interfaceC3366d;
                aVar.getClass();
                AbstractC0541i a10 = this.f766d;
                Intrinsics.checkNotNullParameter(a10, "a");
                Intrinsics.checkNotNullParameter(b10, "b");
                if (aVar.b(a10, b10, true, Td.d.f8211a)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final Collection<p174kotlin.reflect.jvm.internal.impl.types.P> c() {
            List<p174kotlin.reflect.jvm.internal.impl.types.P> listL0 = this.f766d.L0();
            if (listL0 != null) {
                return listL0;
            }
            j(1);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.types.P d() {
            return p093fe.i.c(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final p394yd.W f() {
            p394yd.W w10 = this.f765c;
            if (w10 != null) {
                return w10;
            }
            j(5);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        @NotNull
        public final List<p394yd.Y> getParameters() {
            List<p394yd.Y> listEmptyList = Collections.emptyList();
            if (listEmptyList != null) {
                return listEmptyList;
            }
            j(2);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        @NotNull
        public final List<p174kotlin.reflect.jvm.internal.impl.types.P> h(@NotNull List<p174kotlin.reflect.jvm.internal.impl.types.P> list) {
            if (list == null) {
                j(7);
                throw null;
            }
            List<p174kotlin.reflect.jvm.internal.impl.types.P> listG0 = this.f766d.G0(list);
            if (listG0 != null) {
                return listG0;
            }
            j(8);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
        public final void i(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10) {
            if (p10 != null) {
                this.f766d.K0(p10);
            } else {
                j(6);
                throw null;
            }
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        @NotNull
        public final p378xd.j p() {
            p378xd.j jVarE = Wd.e.e(this.f766d);
            if (jVarE != null) {
                return jVarE;
            }
            j(4);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        @NotNull
        public final InterfaceC3366d q() {
            AbstractC0541i abstractC0541i = this.f766d;
            if (abstractC0541i != null) {
                return abstractC0541i;
            }
            j(3);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
        public final boolean r() {
            return true;
        }

        public final String toString() {
            return this.f766d.getName().f32399a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0541i(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Variance variance, boolean z10, int i10, @NotNull p394yd.T t10, @NotNull p394yd.W w10) {
        super(interfaceC3369g, gVar, fVar, t10);
        if (nVar == null) {
            H(0);
            throw null;
        }
        if (interfaceC3369g == null) {
            H(1);
            throw null;
        }
        if (gVar == null) {
            H(2);
            throw null;
        }
        if (fVar == null) {
            H(3);
            throw null;
        }
        if (variance == null) {
            H(4);
            throw null;
        }
        if (t10 == null) {
            H(5);
            throw null;
        }
        if (w10 == null) {
            H(6);
            throw null;
        }
        this.f754e = variance;
        this.f755f = z10;
        this.f756g = i10;
        this.f757h = nVar.e(new a(nVar, w10));
        this.f758i = nVar.e(new b(fVar));
        this.f759j = nVar;
    }

    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = Constants.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Bd.AbstractC0548p
    @NotNull
    /* JADX INFO: renamed from: A0 */
    public final InterfaceC3372j G0() {
        return this;
    }

    @Override // p394yd.Y
    public final boolean F() {
        return this.f755f;
    }

    @NotNull
    public List<p174kotlin.reflect.jvm.internal.impl.types.P> G0(@NotNull List<p174kotlin.reflect.jvm.internal.impl.types.P> list) {
        if (list == null) {
            H(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        H(13);
        throw null;
    }

    public abstract void K0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10);

    @NotNull
    public abstract List<p174kotlin.reflect.jvm.internal.impl.types.P> L0();

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final p394yd.Y G0() {
        return this;
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3366d G0() {
        return this;
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3369g G0() {
        return this;
    }

    @Override // p394yd.Y
    @NotNull
    public final List<p174kotlin.reflect.jvm.internal.impl.types.P> getUpperBounds() {
        List<p174kotlin.reflect.jvm.internal.impl.types.P> listN = ((c) k()).n();
        if (listN != null) {
            return listN;
        }
        H(8);
        throw null;
    }

    @Override // p394yd.Y
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.n h0() {
        p174kotlin.reflect.jvm.internal.impl.storage.n nVar = this.f759j;
        if (nVar != null) {
            return nVar;
        }
        H(14);
        throw null;
    }

    @Override // p394yd.Y
    public final int i() {
        return this.f756g;
    }

    @Override // p394yd.Y, p394yd.InterfaceC3366d
    @NotNull
    public final p0 k() {
        p0 p0VarInvoke = this.f757h.invoke();
        if (p0VarInvoke != null) {
            return p0VarInvoke;
        }
        H(9);
        throw null;
    }

    @Override // p394yd.Y
    @NotNull
    public final Variance o() {
        Variance variance = this.f754e;
        if (variance != null) {
            return variance;
        }
        H(7);
        throw null;
    }

    @Override // p394yd.Y
    public final boolean o0() {
        return false;
    }

    @Override // p394yd.InterfaceC3366d
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.Y u() {
        p174kotlin.reflect.jvm.internal.impl.types.Y yInvoke = this.f758i.invoke();
        if (yInvoke != null) {
            return yInvoke;
        }
        H(10);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        StringBuilder builder = (StringBuilder) d10;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i10 = p174kotlin.reflect.jvm.internal.impl.renderer.t.f32555g;
        p174kotlin.reflect.jvm.internal.impl.renderer.t.this.a0(this, builder, true);
        return (R) Unit.f31176a;
    }
}
