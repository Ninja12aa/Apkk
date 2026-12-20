package Td;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.C;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3372j;
import p394yd.InterfaceC3373k;
import p394yd.InterfaceC3385x;
import p394yd.J;
import p394yd.O;
import p394yd.U;

/* JADX INFO: compiled from: DescriptorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8218a = 0;

    static {
        new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmName");
    }

    private i() {
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case Build.API_LEVELS.API_22 /* 22 */:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case Build.API_LEVELS.API_22 /* 22 */:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 57:
            case 58:
            case 59:
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case Build.API_LEVELS.API_22 /* 22 */:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = S0.f24292a;
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = Constants.NAME;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[1] = "getContainingModule";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case AbstractActivityC2525f2.f24701q /* 60 */:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case Build.API_LEVELS.API_22 /* 22 */:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[2] = "isSubtypeOfClass";
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case Build.API_LEVELS.API_22 /* 22 */:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull LinkedHashSet linkedHashSet) {
        if (aVar == null) {
            a(73);
            throw null;
        }
        if (linkedHashSet.contains(aVar)) {
            return;
        }
        Iterator<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> it = aVar.G0().q().iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.a aVarA = it.next().G0();
            b(aVarA, linkedHashSet);
            linkedHashSet.add(aVarA);
        }
    }

    @NotNull
    public static InterfaceC3364b c(@NotNull P p10) {
        if (p10 == null) {
            a(45);
            throw null;
        }
        p0 p0VarM0 = p10.M0();
        if (p0VarM0 == null) {
            a(46);
            throw null;
        }
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) p0VarM0.q();
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        a(47);
        throw null;
    }

    @NotNull
    public static InterfaceC3385x d(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(21);
            throw null;
        }
        InterfaceC3385x interfaceC3385xE = e(interfaceC3369g);
        if (interfaceC3385xE != null) {
            return interfaceC3385xE;
        }
        a(22);
        throw null;
    }

    @Nullable
    public static InterfaceC3385x e(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(23);
            throw null;
        }
        while (interfaceC3369g != null) {
            if (interfaceC3369g instanceof InterfaceC3385x) {
                return (InterfaceC3385x) interfaceC3369g;
            }
            if (interfaceC3369g instanceof J) {
                return ((J) interfaceC3369g).v0();
            }
            interfaceC3369g = interfaceC3369g.e();
        }
        return null;
    }

    @NotNull
    public static U f(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(82);
            throw null;
        }
        if (interfaceC3369g instanceof O) {
            interfaceC3369g = ((O) interfaceC3369g).B0();
        }
        if (interfaceC3369g instanceof InterfaceC3372j) {
            U.a aVarA = ((InterfaceC3372j) interfaceC3369g).j().a();
            if (aVarA != null) {
                return aVarA;
            }
            a(83);
            throw null;
        }
        U.a aVar = U.f38019a;
        if (aVar != null) {
            return aVar;
        }
        a(84);
        throw null;
    }

    @NotNull
    public static p174kotlin.reflect.jvm.internal.impl.name.d g(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g != null) {
            p174kotlin.reflect.jvm.internal.impl.name.c cVarH = h(interfaceC3369g);
            return cVarH != null ? cVarH.f32390a : g(interfaceC3369g.e()).a(interfaceC3369g.getName());
        }
        a(2);
        throw null;
    }

    @Nullable
    public static p174kotlin.reflect.jvm.internal.impl.name.c h(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(5);
            throw null;
        }
        if ((interfaceC3369g instanceof InterfaceC3385x) || p093fe.i.f(interfaceC3369g)) {
            return p174kotlin.reflect.jvm.internal.impl.name.c.f32389d;
        }
        if (interfaceC3369g instanceof J) {
            return ((J) interfaceC3369g).d();
        }
        if (interfaceC3369g instanceof C) {
            return ((C) interfaceC3369g).d();
        }
        return null;
    }

    @Nullable
    public static <D extends InterfaceC3369g> D i(@Nullable InterfaceC3369g interfaceC3369g, @NotNull Class<D> cls, boolean z10) {
        if (interfaceC3369g == null) {
            return null;
        }
        if (z10) {
            interfaceC3369g = (D) interfaceC3369g.e();
        }
        while (interfaceC3369g != null) {
            if (cls.isInstance(interfaceC3369g)) {
                return (D) interfaceC3369g;
            }
            interfaceC3369g = (D) interfaceC3369g.e();
        }
        return null;
    }

    @Nullable
    public static InterfaceC3364b j(@NotNull InterfaceC3364b interfaceC3364b) {
        if (interfaceC3364b == null) {
            a(44);
            throw null;
        }
        Iterator<P> it = interfaceC3364b.k().n().iterator();
        while (it.hasNext()) {
            InterfaceC3364b interfaceC3364bC = c(it.next());
            if (interfaceC3364bC.f() != ClassKind.INTERFACE) {
                return interfaceC3364bC;
            }
        }
        return null;
    }

    public static boolean k(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g != null) {
            return n(interfaceC3369g, ClassKind.CLASS) && interfaceC3369g.getName().equals(p174kotlin.reflect.jvm.internal.impl.name.h.f32404b);
        }
        a(34);
        throw null;
    }

    public static boolean l(@Nullable InterfaceC3369g interfaceC3369g) {
        return n(interfaceC3369g, ClassKind.OBJECT) && ((InterfaceC3364b) interfaceC3369g).z();
    }

    public static boolean m(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g != null) {
            return n(interfaceC3369g, ClassKind.ENUM_ENTRY);
        }
        a(36);
        throw null;
    }

    public static boolean n(@Nullable InterfaceC3369g interfaceC3369g, @NotNull ClassKind classKind) {
        if (classKind != null) {
            return (interfaceC3369g instanceof InterfaceC3364b) && ((InterfaceC3364b) interfaceC3369g).f() == classKind;
        }
        a(37);
        throw null;
    }

    public static boolean o(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(1);
            throw null;
        }
        while (interfaceC3369g != null) {
            if (k(interfaceC3369g) || ((interfaceC3369g instanceof InterfaceC3373k) && ((InterfaceC3373k) interfaceC3369g).getVisibility() == C3376n.f38047f)) {
                return true;
            }
            interfaceC3369g = interfaceC3369g.e();
        }
        return false;
    }

    public static boolean p(@NotNull P p10, @NotNull InterfaceC3364b interfaceC3364b) {
        if (p10 == null) {
            a(30);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(31);
            throw null;
        }
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ == null) {
            return false;
        }
        InterfaceC3369g interfaceC3369gA = interfaceC3366dQ.G0();
        return (interfaceC3369gA instanceof InterfaceC3366d) && interfaceC3364b.k().equals(((InterfaceC3366d) interfaceC3369gA).k());
    }

    public static boolean q(@Nullable InterfaceC3367e interfaceC3367e) {
        return (n(interfaceC3367e, ClassKind.CLASS) || n(interfaceC3367e, ClassKind.INTERFACE)) && ((InterfaceC3364b) interfaceC3367e).l() == Modality.SEALED;
    }

    public static boolean r(@NotNull P p10, @NotNull InterfaceC3364b interfaceC3364b) {
        if (p10 == null) {
            a(32);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(33);
            throw null;
        }
        if (p(p10, interfaceC3364b)) {
            return true;
        }
        Iterator<P> it = p10.M0().n().iterator();
        while (it.hasNext()) {
            if (r(it.next(), interfaceC3364b)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(@Nullable InterfaceC3369g interfaceC3369g) {
        return interfaceC3369g != null && (interfaceC3369g.e() instanceof C);
    }

    @NotNull
    public static <D extends CallableMemberDescriptor> D t(@NotNull D d10) {
        if (d10 == null) {
            a(59);
            throw null;
        }
        while (d10.f() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection<? extends CallableMemberDescriptor> collectionQ = d10.q();
            if (collectionQ.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d10);
            }
            d10 = (D) collectionQ.iterator().next();
        }
        return d10;
    }
}
