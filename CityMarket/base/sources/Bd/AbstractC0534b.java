package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;

/* JADX INFO: renamed from: Bd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0534b extends E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.name.f f735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<p174kotlin.reflect.jvm.internal.impl.types.Y> f736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<Zd.l> f737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.storage.i<p394yd.P> f738e;

    /* JADX INFO: renamed from: Bd.b$a */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class a implements Function0<p174kotlin.reflect.jvm.internal.impl.types.Y> {
        public a() {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p174kotlin.reflect.jvm.internal.impl.types.Y invoke() {
            AbstractC0534b abstractC0534b = AbstractC0534b.this;
            Zd.l lVarE0 = abstractC0534b.E0();
            C0533a c0533a = new C0533a(this);
            p093fe.g gVar = D0.f32689a;
            return p093fe.i.f(abstractC0534b) ? p093fe.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, abstractC0534b.toString()) : D0.n(abstractC0534b.k(), lVarE0, c0533a);
        }
    }

    /* JADX INFO: renamed from: Bd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class C0009b implements Function0<Zd.l> {
        public C0009b() {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Zd.l invoke() {
            return new Zd.h(AbstractC0534b.this.E0());
        }
    }

    /* JADX INFO: renamed from: Bd.b$c */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class c implements Function0<p394yd.P> {
        public c() {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p394yd.P invoke() {
            return new C0556y(AbstractC0534b.this);
        }
    }

    public AbstractC0534b(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        if (nVar == null) {
            A0(0);
            throw null;
        }
        if (fVar == null) {
            A0(1);
            throw null;
        }
        this.f735b = fVar;
        this.f736c = nVar.e(new a());
        this.f737d = nVar.e(new C0009b());
        this.f738e = nVar.e(new c());
    }

    public static /* synthetic */ void A0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = Constants.NAME;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public Zd.l E0() {
        Zd.l lVarK = K(Wd.e.i(Td.i.d(this)));
        if (lVarK != null) {
            return lVarK;
        }
        A0(17);
        throw null;
    }

    @Override // p394yd.V
    @NotNull
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public InterfaceC3364b b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return typeSubstitutor.f32733a.f() ? this : new D(this, typeSubstitutor);
        }
        A0(18);
        throw null;
    }

    @Override // Bd.E
    @NotNull
    public Zd.l H(@NotNull z0 z0Var, @NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar == null) {
            A0(11);
            throw null;
        }
        if (!z0Var.f()) {
            return new Zd.u(K(gVar), TypeSubstitutor.e(z0Var));
        }
        Zd.l lVarK = K(gVar);
        if (lVarK != null) {
            return lVarK;
        }
        A0(12);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public List<p394yd.P> H0() {
        List<p394yd.P> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        A0(6);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final p394yd.P J0() {
        p394yd.P pInvoke = this.f738e.invoke();
        if (pInvoke != null) {
            return pInvoke;
        }
        A0(5);
        throw null;
    }

    @Override // Bd.E, p394yd.InterfaceC3364b, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3364b G0() {
        return this;
    }

    @Override // Bd.E, p394yd.InterfaceC3364b, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3366d G0() {
        return this;
    }

    @Override // Bd.E, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3369g G0() {
        return this;
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public final Zd.l b0(@NotNull z0 z0Var) {
        Zd.l lVarH = H(z0Var, Wd.e.i(Td.i.d(this)));
        if (lVarH != null) {
            return lVarH;
        }
        A0(16);
        throw null;
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        p174kotlin.reflect.jvm.internal.impl.name.f fVar = this.f735b;
        if (fVar != null) {
            return fVar;
        }
        A0(2);
        throw null;
    }

    @Override // p394yd.InterfaceC3364b, p394yd.InterfaceC3366d
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.Y u() {
        p174kotlin.reflect.jvm.internal.impl.types.Y yInvoke = this.f736c.invoke();
        if (yInvoke != null) {
            return yInvoke;
        }
        A0(20);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) ((kotlin.reflect.jvm.internal.impl.renderer.t.a) interfaceC3371i).f(this, (StringBuilder) d10);
    }

    @Override // p394yd.InterfaceC3364b
    @NotNull
    public Zd.l y0() {
        Zd.l lVarInvoke = this.f737d.invoke();
        if (lVarInvoke != null) {
            return lVarInvoke;
        }
        A0(4);
        throw null;
    }
}
