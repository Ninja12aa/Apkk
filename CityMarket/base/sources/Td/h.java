package Td;

import Bd.C0543k;
import Bd.N;
import Bd.O;
import Bd.Q;
import Bd.S;
import Bd.Y;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.C3384w;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.M;
import p394yd.T;

/* JADX INFO: compiled from: DescriptorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: compiled from: DescriptorFactory.java */
    public static class a extends C0543k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceC3364b interfaceC3364b, @NotNull T t10, boolean z10) {
            AbstractC3377o abstractC3377o;
            super(interfaceC3364b, null, zd.g.a.f38361b, true, CallableMemberDescriptor.Kind.DECLARATION, t10);
            if (interfaceC3364b == null) {
                H(0);
                throw null;
            }
            if (t10 == null) {
                H(1);
                throw null;
            }
            p409zd.g.f38359k3.getClass();
            List listEmptyList = Collections.emptyList();
            int i10 = i.f8218a;
            ClassKind classKindF = interfaceC3364b.f();
            if (classKindF == ClassKind.ENUM_CLASS || classKindF.isSingleton()) {
                abstractC3377o = C3376n.f38042a;
                if (abstractC3377o == null) {
                    i.a(49);
                    throw null;
                }
            } else if (i.q(interfaceC3364b)) {
                if (z10) {
                    abstractC3377o = C3376n.f38044c;
                    if (abstractC3377o == null) {
                        i.a(50);
                        throw null;
                    }
                } else {
                    abstractC3377o = C3376n.f38042a;
                    if (abstractC3377o == null) {
                        i.a(51);
                        throw null;
                    }
                }
            } else if (i.k(interfaceC3364b)) {
                abstractC3377o = C3376n.f38052k;
                if (abstractC3377o == null) {
                    i.a(52);
                    throw null;
                }
            } else {
                abstractC3377o = C3376n.f38046e;
                if (abstractC3377o == null) {
                    i.a(53);
                    throw null;
                }
            }
            V0(listEmptyList, abstractC3377o);
        }

        public static /* synthetic */ void H(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case Build.API_LEVELS.API_33 /* 33 */:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case Build.API_LEVELS.API_34 /* 34 */:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Nullable
    public static Q b(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @Nullable P p10, @Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull p409zd.g gVar, int i10) {
        if (gVar == null) {
            a(33);
            throw null;
        }
        if (p10 == null) {
            return null;
        }
        return new Q(aVar, new p014ae.c(aVar, p10, fVar, null), gVar, p174kotlin.reflect.jvm.internal.impl.name.g.a(i10));
    }

    @NotNull
    public static O c(@NotNull p409zd.g gVar, @NotNull M m10) {
        if (m10 == null) {
            a(13);
            throw null;
        }
        if (gVar != null) {
            return i(m10, gVar, true, m10.j());
        }
        a(14);
        throw null;
    }

    @NotNull
    public static Bd.P d(@NotNull M m10, @NotNull p409zd.g gVar, @NotNull zd.g.a.C0515a c0515a) {
        if (m10 == null) {
            a(0);
            throw null;
        }
        if (gVar == null) {
            a(1);
            throw null;
        }
        if (c0515a == null) {
            a(2);
            throw null;
        }
        T tJ = m10.j();
        if (tJ != null) {
            return j(m10, gVar, c0515a, true, m10.getVisibility(), tJ);
        }
        a(6);
        throw null;
    }

    @Nullable
    public static N e(@NotNull InterfaceC3364b interfaceC3364b) {
        if (interfaceC3364b == null) {
            a(26);
            throw null;
        }
        InterfaceC3385x interfaceC3385xD = i.d(interfaceC3364b);
        C3384w<A> c3384w = B.f8208a;
        Intrinsics.checkNotNullParameter(interfaceC3385xD, "<this>");
        A a10 = (A) interfaceC3385xD.y(B.f8208a);
        if (a10 == null) {
            a10 = c.f8210a;
        }
        InterfaceC3364b interfaceC3364bA = a10.a(interfaceC3385xD);
        if (interfaceC3364bA == null) {
            return null;
        }
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        Modality modality = Modality.FINAL;
        C3376n.h hVar = C3376n.f38046e;
        p174kotlin.reflect.jvm.internal.impl.name.f fVar = p378xd.p.f37446b;
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.SYNTHESIZED;
        N nM0 = N.M0(interfaceC3364b, c0515a, modality, hVar, false, fVar, kind, interfaceC3364b.j());
        O o10 = new O(nM0, c0515a, modality, hVar, false, false, false, kind, null, interfaceC3364b.j());
        nM0.O0(o10, null, null, null);
        o0.f32825b.getClass();
        o0 attributes = o0.f32826c;
        p0 constructor = interfaceC3364bA.k();
        List arguments = Collections.singletonList(new y0(interfaceC3364b.u()));
        p174kotlin.reflect.jvm.internal.impl.types.T t10 = p174kotlin.reflect.jvm.internal.impl.types.T.f32717a;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        nM0.Q0(p174kotlin.reflect.jvm.internal.impl.types.T.e(attributes, constructor, arguments, false, null), Collections.emptyList(), null, null, Collections.emptyList());
        o10.M0(nM0.getReturnType());
        return nM0;
    }

    @NotNull
    public static S f(@NotNull InterfaceC3364b interfaceC3364b) {
        if (interfaceC3364b == null) {
            a(24);
            throw null;
        }
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        S sU0 = S.U0(interfaceC3364b, c0515a, p378xd.p.f37447c, CallableMemberDescriptor.Kind.SYNTHESIZED, interfaceC3364b.j());
        return sU0.N0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new Y(sU0, null, 0, c0515a, p174kotlin.reflect.jvm.internal.impl.name.f.j("value"), Wd.e.e(interfaceC3364b).v(), false, false, false, null, interfaceC3364b.j())), interfaceC3364b.u(), Modality.FINAL, C3376n.f38046e);
    }

    @NotNull
    public static S g(@NotNull InterfaceC3364b interfaceC3364b) {
        if (interfaceC3364b != null) {
            p409zd.g.f38359k3.getClass();
            return S.U0(interfaceC3364b, zd.g.a.f38361b, p378xd.p.f37445a, CallableMemberDescriptor.Kind.SYNTHESIZED, interfaceC3364b.j()).N0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Wd.e.e(interfaceC3364b).i(Variance.INVARIANT, interfaceC3364b.u()), Modality.FINAL, C3376n.f38046e);
        }
        a(22);
        throw null;
    }

    @Nullable
    public static Q h(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @Nullable P p10, @NotNull p409zd.g gVar) {
        if (gVar == null) {
            a(31);
            throw null;
        }
        if (p10 == null) {
            return null;
        }
        return new Q(aVar, new p014ae.d(aVar, p10, null), gVar);
    }

    @NotNull
    public static O i(@NotNull M m10, @NotNull p409zd.g gVar, boolean z10, @NotNull T t10) {
        if (m10 == null) {
            a(17);
            throw null;
        }
        if (gVar == null) {
            a(18);
            throw null;
        }
        if (t10 != null) {
            return new O(m10, gVar, m10.l(), m10.getVisibility(), z10, false, false, CallableMemberDescriptor.Kind.DECLARATION, null, t10);
        }
        a(19);
        throw null;
    }

    @NotNull
    public static Bd.P j(@NotNull M m10, @NotNull p409zd.g gVar, @NotNull p409zd.g gVar2, boolean z10, @NotNull AbstractC3377o abstractC3377o, @NotNull T t10) {
        if (m10 == null) {
            a(7);
            throw null;
        }
        if (gVar == null) {
            a(8);
            throw null;
        }
        if (gVar2 == null) {
            a(9);
            throw null;
        }
        if (abstractC3377o == null) {
            a(10);
            throw null;
        }
        if (t10 == null) {
            a(11);
            throw null;
        }
        Bd.P p10 = new Bd.P(m10, gVar, m10.l(), abstractC3377o, z10, false, false, CallableMemberDescriptor.Kind.DECLARATION, null, t10);
        p10.f706m = Bd.P.L0(p10, m10.getType(), gVar2);
        return p10;
    }

    public static boolean k(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
        if (eVar.f() == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            InterfaceC3369g interfaceC3369gE = eVar.e();
            int i10 = i.f8218a;
            if (i.n(interfaceC3369gE, ClassKind.ENUM_CLASS)) {
                return true;
            }
        }
        return false;
    }
}
