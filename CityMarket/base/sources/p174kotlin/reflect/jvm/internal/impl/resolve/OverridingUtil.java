package p174kotlin.reflect.jvm.internal.impl.resolve;

import Bd.AbstractC0555x;
import Bd.N;
import Td.i;
import Td.l;
import Td.n;
import Td.o;
import Td.p;
import Td.q;
import Td.r;
import Td.s;
import Td.t;
import Td.u;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.C3050h;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import p174kotlin.reflect.jvm.internal.impl.types.checker.e;
import p174kotlin.reflect.jvm.internal.impl.types.checker.f;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.M;
import p394yd.O;
import p394yd.Y;
import p394yd.f0;

/* JADX INFO: loaded from: classes3.dex */
public class OverridingUtil {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<ExternalOverridabilityCondition> f32618e = CollectionsKt.i0(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final OverridingUtil f32619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f32620g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f32622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e.a f32623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2<P, P, Boolean> f32624d;

    public static class OverrideCompatibilityInfo {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final OverrideCompatibilityInfo f32625c = new OverrideCompatibilityInfo(Result.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Result f32626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f32627b;

        public enum Result {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public OverrideCompatibilityInfo(@NotNull Result result, @NotNull String str) {
            if (result == null) {
                a(3);
                throw null;
            }
            if (str == null) {
                a(4);
                throw null;
            }
            this.f32626a = result;
            this.f32627b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = "success";
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        @NotNull
        public static OverrideCompatibilityInfo c(@NotNull String str) {
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, str);
        }

        @NotNull
        public final Result b() {
            Result result = this.f32626a;
            if (result != null) {
                return result;
            }
            a(5);
            throw null;
        }

        public final String toString() {
            return this.f32626a + ": " + this.f32627b;
        }
    }

    public static class a implements e.a {
        public static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.e.a
        public final boolean a(@NotNull p0 p0Var, @NotNull p0 p0Var2) {
            if (p0Var == null) {
                b(0);
                throw null;
            }
            if (p0Var2 != null) {
                return p0Var.equals(p0Var2);
            }
            b(1);
            throw null;
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f32630c;

        static {
            int[] iArr = new int[Modality.values().length];
            f32630c = iArr;
            try {
                iArr[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32630c[Modality.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32630c[Modality.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32630c[Modality.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OverrideCompatibilityInfo.Result.values().length];
            f32629b = iArr2;
            try {
                iArr2[OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32629b[OverrideCompatibilityInfo.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32629b[OverrideCompatibilityInfo.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.Result.values().length];
            f32628a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f32628a[ExternalOverridabilityCondition.Result.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f32628a[ExternalOverridabilityCondition.Result.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        a aVar = new a();
        f32620g = aVar;
        f32619f = new OverridingUtil(aVar, g.a.f32756a, f.a.f32755a, null);
    }

    private OverridingUtil(@NotNull e.a aVar, @NotNull g gVar, @NotNull f fVar, @Nullable Function2<P, P, Boolean> function2) {
        if (aVar == null) {
            a(5);
            throw null;
        }
        if (gVar == null) {
            a(6);
            throw null;
        }
        if (fVar == null) {
            a(7);
            throw null;
        }
        this.f32623c = aVar;
        this.f32621a = gVar;
        this.f32622b = fVar;
        this.f32624d = function2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case Build.API_LEVELS.API_22 /* 22 */:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[0] = "firstParameters";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                objArr[0] = Constants.NAME;
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case AbstractActivityC2525f2.f24701q /* 60 */:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(@NotNull P p10, @NotNull P p11, @NotNull TypeCheckerState typeCheckerState) {
        if (p10 == null) {
            a(44);
            throw null;
        }
        if (p11 == null) {
            a(45);
            throw null;
        }
        if (A.d(p10) && A.d(p11)) {
            return true;
        }
        C3050h c3050h = C3050h.f32803a;
        F0 f0P0 = p10.P0();
        F0 f0P1 = p11.P0();
        c3050h.getClass();
        return C3050h.e(typeCheckerState, f0P0, f0P1);
    }

    public static void c(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull LinkedHashSet linkedHashSet) {
        if (callableMemberDescriptor == null) {
            a(17);
            throw null;
        }
        if (callableMemberDescriptor.f().isReal()) {
            linkedHashSet.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.q().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator<? extends CallableMemberDescriptor> it = callableMemberDescriptor.q().iterator();
        while (it.hasNext()) {
            c(it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar) {
        p394yd.P pL0 = aVar.l0();
        ArrayList arrayList = new ArrayList();
        if (pL0 != null) {
            arrayList.add(pL0.getType());
        }
        Iterator<f0> it = aVar.h().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    @NotNull
    public static OverridingUtil e(@NotNull g.a aVar, @NotNull Td.f fVar) {
        if (aVar != null) {
            return new OverridingUtil(fVar, aVar, f.a.f32755a, null);
        }
        a(3);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(@NotNull Collection collection, @NotNull InterfaceC3364b interfaceC3364b, @NotNull l lVar) {
        Modality modalityL;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(84);
            throw null;
        }
        ArrayList arrayListF = CollectionsKt.F(collection, new q(interfaceC3364b));
        boolean zIsEmpty = arrayListF.isEmpty();
        if (!zIsEmpty) {
            collection = arrayListF;
        }
        Iterator it = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            if (!it.hasNext()) {
                if (interfaceC3364b.L() && interfaceC3364b.l() != Modality.ABSTRACT && interfaceC3364b.l() != Modality.SEALED) {
                    z10 = true;
                }
                if (z11 && !z12) {
                    modalityL = Modality.OPEN;
                    if (modalityL != null) {
                        break;
                    }
                    a(89);
                    throw null;
                }
                if (!z11 && z12) {
                    modalityL = z10 ? interfaceC3364b.l() : Modality.ABSTRACT;
                    if (modalityL != null) {
                        break;
                    }
                    a(90);
                    throw null;
                }
                HashSet<CallableMemberDescriptor> hashSet = new HashSet();
                for (CallableMemberDescriptor callableMemberDescriptor : collection) {
                    if (callableMemberDescriptor == null) {
                        a(15);
                        throw null;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    c(callableMemberDescriptor, linkedHashSet);
                    hashSet.addAll(linkedHashSet);
                }
                if (!hashSet.isEmpty()) {
                    InterfaceC3385x interfaceC3385xJ = Wd.e.j((InterfaceC3369g) hashSet.iterator().next());
                    Intrinsics.checkNotNullParameter(interfaceC3385xJ, "<this>");
                }
                n nVar = new n();
                if (hashSet.size() > 1) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    for (Object obj : hashSet) {
                        Iterator it2 = linkedHashSet2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                linkedHashSet2.add(obj);
                                break;
                            }
                            Pair<p174kotlin.reflect.jvm.internal.impl.descriptors.a, p174kotlin.reflect.jvm.internal.impl.descriptors.a> pairInvoke = nVar.invoke(obj, it2.next());
                            p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar = pairInvoke.f31174a;
                            p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = pairInvoke.f31175b;
                            if (!s(aVar, aVar2)) {
                                if (s(aVar2, aVar)) {
                                    break;
                                }
                            } else {
                                it2.remove();
                            }
                        }
                    }
                    hashSet = linkedHashSet2;
                }
                Modality modalityL2 = interfaceC3364b.l();
                if (modalityL2 == null) {
                    a(92);
                    throw null;
                }
                Modality modality = Modality.ABSTRACT;
                for (CallableMemberDescriptor callableMemberDescriptor2 : hashSet) {
                    Modality modalityL3 = (z10 && callableMemberDescriptor2.l() == Modality.ABSTRACT) ? modalityL2 : callableMemberDescriptor2.l();
                    if (modalityL3.compareTo(modality) < 0) {
                        modality = modalityL3;
                    }
                }
                if (modality != null) {
                    modalityL = modality;
                    break;
                } else {
                    a(93);
                    throw null;
                }
            }
            CallableMemberDescriptor callableMemberDescriptor3 = (CallableMemberDescriptor) it.next();
            int i10 = b.f32630c[callableMemberDescriptor3.l().ordinal()];
            if (i10 == 1) {
                modalityL = Modality.FINAL;
                if (modalityL != null) {
                    break;
                }
                a(88);
                throw null;
            }
            if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor3);
            }
            if (i10 == 3) {
                z11 = true;
            } else if (i10 == 4) {
                z12 = true;
            }
        }
        CallableMemberDescriptor callableMemberDescriptorY = ((CallableMemberDescriptor) u(collection, new p())).Y(interfaceC3364b, modalityL, zIsEmpty ? C3376n.f38049h : C3376n.f38048g, CallableMemberDescriptor.Kind.FAKE_OVERRIDE);
        lVar.c(callableMemberDescriptorY, collection);
        lVar.a(callableMemberDescriptorY);
    }

    @NotNull
    public static OverridingUtil h(@NotNull g gVar) {
        if (gVar != null) {
            return new OverridingUtil(f32620g, gVar, f.a.f32755a, null);
        }
        a(0);
        throw null;
    }

    @NotNull
    public static ArrayList i(@NotNull Object obj, @NotNull LinkedList linkedList, @NotNull Function1 function1, @NotNull Function1 function2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        if (function1 == null) {
            a(99);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                OverrideCompatibilityInfo.Result resultL = l(aVar, aVar2);
                if (resultL == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (resultL == OverrideCompatibilityInfo.Result.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static OverrideCompatibilityInfo k(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        boolean z10;
        OverrideCompatibilityInfo overrideCompatibilityInfoC;
        if (aVar == null) {
            a(38);
            throw null;
        }
        if (aVar2 == null) {
            a(39);
            throw null;
        }
        boolean z11 = aVar instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e;
        if ((z11 && !(aVar2 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e)) || (((z10 = aVar instanceof M)) && !(aVar2 instanceof M))) {
            return OverrideCompatibilityInfo.c("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + aVar);
        }
        if (!aVar.getName().equals(aVar2.getName())) {
            return OverrideCompatibilityInfo.c("Name mismatch");
        }
        if ((aVar.l0() == null) != (aVar2.l0() == null)) {
            overrideCompatibilityInfoC = OverrideCompatibilityInfo.c("Receiver presence mismatch");
        } else {
            overrideCompatibilityInfoC = aVar.h().size() != aVar2.h().size() ? OverrideCompatibilityInfo.c("Value parameter number mismatch") : null;
        }
        if (overrideCompatibilityInfoC != null) {
            return overrideCompatibilityInfoC;
        }
        return null;
    }

    @Nullable
    public static OverrideCompatibilityInfo.Result l(p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        OverridingUtil overridingUtil = f32619f;
        OverrideCompatibilityInfo.Result resultB = overridingUtil.n(aVar2, aVar, null).b();
        OverrideCompatibilityInfo.Result resultB2 = overridingUtil.o(aVar, aVar2, null, false).b();
        OverrideCompatibilityInfo.Result result = OverrideCompatibilityInfo.Result.OVERRIDABLE;
        if (resultB == result && resultB2 == result) {
            return result;
        }
        OverrideCompatibilityInfo.Result result2 = OverrideCompatibilityInfo.Result.CONFLICT;
        return (resultB == result2 || resultB2 == result2) ? result2 : OverrideCompatibilityInfo.Result.INCOMPATIBLE;
    }

    public static boolean m(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(65);
            throw null;
        }
        if (aVar2 == null) {
            a(66);
            throw null;
        }
        P returnType = aVar.getReturnType();
        P returnType2 = aVar2.getReturnType();
        if (!r(aVar, aVar2)) {
            return false;
        }
        TypeCheckerState typeCheckerStateG = f32619f.g(aVar.getTypeParameters(), aVar2.getTypeParameters());
        if (aVar instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e) {
            return q(aVar, returnType, aVar2, returnType2, typeCheckerStateG);
        }
        if (!(aVar instanceof M)) {
            throw new IllegalArgumentException("Unexpected callable: " + aVar.getClass());
        }
        M m10 = (M) aVar;
        M m11 = (M) aVar2;
        O oG = m10.g();
        O oG2 = m11.g();
        if (!((oG == null || oG2 == null) ? true : r(oG, oG2))) {
            return false;
        }
        if (!m10.j0() || !m11.j0()) {
            return (m10.j0() || !m11.j0()) && q(aVar, returnType, aVar2, returnType2, typeCheckerStateG);
        }
        C3050h c3050h = C3050h.f32803a;
        F0 f0P0 = returnType.P0();
        F0 f0P1 = returnType2.P0();
        c3050h.getClass();
        return C3050h.e(typeCheckerStateG, f0P0, f0P1);
    }

    public static boolean q(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull P p10, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, @NotNull P p11, @NotNull TypeCheckerState state) {
        if (aVar == null) {
            a(71);
            throw null;
        }
        if (p10 == null) {
            a(72);
            throw null;
        }
        if (aVar2 == null) {
            a(73);
            throw null;
        }
        if (p11 == null) {
            a(74);
            throw null;
        }
        C3050h c3050h = C3050h.f32803a;
        F0 subType = p10.P0();
        F0 superType = p11.P0();
        c3050h.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return C3050h.i(c3050h, state, subType, superType);
    }

    public static boolean r(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(67);
            throw null;
        }
        if (aVar2 != null) {
            Integer numB = C3376n.b(aVar.getVisibility(), aVar2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean s(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(13);
            throw null;
        }
        if (aVar2 == null) {
            a(14);
            throw null;
        }
        if (!aVar.equals(aVar2) && p174kotlin.reflect.jvm.internal.impl.resolve.a.f32631a.a(aVar.G0(), aVar2.G0(), false, true)) {
            return true;
        }
        p174kotlin.reflect.jvm.internal.impl.descriptors.a aVarG0 = aVar2.G0();
        int i10 = i.f8218a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        i.b(aVar.G0(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (p174kotlin.reflect.jvm.internal.impl.resolve.a.f32631a.a(aVarG0, (p174kotlin.reflect.jvm.internal.impl.descriptors.a) it.next(), false, true)) {
                return true;
            }
        }
        return false;
    }

    public static void t(@NotNull CallableMemberDescriptor callableMemberDescriptor, @Nullable Function1<CallableMemberDescriptor, Unit> function1) {
        AbstractC3377o abstractC3377o;
        AbstractC3377o abstractC3377oD;
        AbstractC3377o abstractC3377o2;
        if (callableMemberDescriptor == null) {
            a(105);
            throw null;
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.q()) {
            if (callableMemberDescriptor2.getVisibility() == C3376n.f38048g) {
                t(callableMemberDescriptor2, function1);
            }
        }
        if (callableMemberDescriptor.getVisibility() != C3376n.f38048g) {
            return;
        }
        Collection<? extends CallableMemberDescriptor> collectionQ = callableMemberDescriptor.q();
        if (collectionQ == null) {
            a(107);
            throw null;
        }
        if (!collectionQ.isEmpty()) {
            Iterator<? extends CallableMemberDescriptor> it = collectionQ.iterator();
            loop3: while (true) {
                abstractC3377o = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    AbstractC3377o visibility = it.next().getVisibility();
                    if (abstractC3377o != null) {
                        Integer numB = C3376n.b(visibility, abstractC3377o);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    abstractC3377o = visibility;
                }
            }
            if (abstractC3377o == null) {
                abstractC3377oD = null;
                break;
            }
            Iterator<? extends CallableMemberDescriptor> it2 = collectionQ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    abstractC3377oD = abstractC3377o;
                    break;
                }
                Integer numB2 = C3376n.b(abstractC3377o, it2.next().getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    abstractC3377oD = null;
                    break;
                }
            }
        } else {
            abstractC3377oD = C3376n.f38052k;
        }
        if (abstractC3377oD == null) {
            abstractC3377oD = null;
            break;
        }
        if (callableMemberDescriptor.f() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            for (CallableMemberDescriptor callableMemberDescriptor3 : collectionQ) {
                if (callableMemberDescriptor3.l() != Modality.ABSTRACT && !callableMemberDescriptor3.getVisibility().equals(abstractC3377oD)) {
                    abstractC3377oD = null;
                    break;
                }
            }
        } else {
            abstractC3377oD = abstractC3377oD.d();
        }
        if (abstractC3377oD == null) {
            if (function1 != null) {
                function1.invoke(callableMemberDescriptor);
            }
            abstractC3377o2 = C3376n.f38046e;
        } else {
            abstractC3377o2 = abstractC3377oD;
        }
        if (callableMemberDescriptor instanceof N) {
            N n10 = (N) callableMemberDescriptor;
            if (abstractC3377o2 == null) {
                N.H(20);
                throw null;
            }
            n10.f676j = abstractC3377o2;
            Iterator it3 = ((M) callableMemberDescriptor).w().iterator();
            while (it3.hasNext()) {
                t((p174kotlin.reflect.jvm.internal.impl.descriptors.f) it3.next(), abstractC3377oD == null ? null : function1);
            }
            return;
        }
        if (callableMemberDescriptor instanceof AbstractC0555x) {
            AbstractC0555x abstractC0555x = (AbstractC0555x) callableMemberDescriptor;
            if (abstractC3377o2 != null) {
                abstractC0555x.f810l = abstractC3377o2;
                return;
            } else {
                AbstractC0555x.H(10);
                throw null;
            }
        }
        Bd.M m10 = (Bd.M) callableMemberDescriptor;
        m10.f672k = abstractC3377o2;
        if (abstractC3377o2 != m10.B0().getVisibility()) {
            m10.f666e = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <H> H u(@NotNull Collection<H> collection, @NotNull Function1<H, p174kotlin.reflect.jvm.internal.impl.descriptors.a> transform) {
        H h10;
        if (transform == 0) {
            a(77);
            throw null;
        }
        if (collection.size() == 1) {
            H h11 = (H) CollectionsKt.H(collection);
            if (h11 != null) {
                return h11;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(transform.invoke(it.next()));
        }
        H h12 = (H) CollectionsKt.H(collection);
        p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) transform.invoke(h12);
        for (H h13 : collection) {
            p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) transform.invoke(h13);
            if (aVar2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(h13);
                    break;
                }
            } while (m(aVar2, (p174kotlin.reflect.jvm.internal.impl.descriptors.a) it2.next()));
            if (m(aVar2, aVar) && !m(aVar, aVar2)) {
                h12 = h13;
            }
        }
        if (arrayList.isEmpty()) {
            if (h12 != null) {
                return h12;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            H h14 = (H) CollectionsKt.H(arrayList);
            if (h14 != null) {
                return h14;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                h10 = null;
                break;
            }
            h10 = (H) it3.next();
        } while (J.a(((p174kotlin.reflect.jvm.internal.impl.descriptors.a) transform.invoke(h10)).getReturnType()));
        if (h10 != null) {
            return h10;
        }
        H h15 = (H) CollectionsKt.H(arrayList);
        if (h15 != null) {
            return h15;
        }
        a(82);
        throw null;
    }

    @NotNull
    public final TypeCheckerState g(@NotNull List<Y> list, @NotNull List<Y> list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        if (list.isEmpty()) {
            u typeSystemContext = new u(null, this.f32623c, this.f32621a, this.f32622b, this.f32624d);
            if (typeSystemContext.f8230e != null) {
                return new t(true, true, typeSystemContext, typeSystemContext.f8229d, typeSystemContext.f8228c);
            }
            Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
            f kotlinTypePreparator = typeSystemContext.f8229d;
            Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
            g kotlinTypeRefiner = typeSystemContext.f8228c;
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return new TypeCheckerState(true, true, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(list.get(i10).k(), list2.get(i10).k());
        }
        u typeSystemContext2 = new u(map, this.f32623c, this.f32621a, this.f32622b, this.f32624d);
        if (typeSystemContext2.f8230e != null) {
            return new t(true, true, typeSystemContext2, typeSystemContext2.f8229d, typeSystemContext2.f8228c);
        }
        Intrinsics.checkNotNullParameter(typeSystemContext2, "typeSystemContext");
        f kotlinTypePreparator2 = typeSystemContext2.f8229d;
        Intrinsics.checkNotNullParameter(kotlinTypePreparator2, "kotlinTypePreparator");
        g kotlinTypeRefiner2 = typeSystemContext2.f8228c;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner2, "kotlinTypeRefiner");
        return new TypeCheckerState(true, true, true, typeSystemContext2, kotlinTypePreparator2, kotlinTypeRefiner2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Collection collection, @NotNull Collection collection2, @NotNull InterfaceC3364b interfaceC3364b, @NotNull l lVar) {
        Integer numB;
        if (fVar == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (interfaceC3364b == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            CallableMemberDescriptor fromCurrent = (CallableMemberDescriptor) it.next();
            if (fromCurrent == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            p220ne.l.f33750c.getClass();
            p220ne.l lVarA = ne.l.b.a();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                CallableMemberDescriptor fromSuper = (CallableMemberDescriptor) it2.next();
                OverrideCompatibilityInfo.Result resultB = n(fromSuper, fromCurrent, interfaceC3364b).b();
                boolean z10 = !C3376n.e(fromSuper.getVisibility()) && C3376n.c(C3376n.f38054m, fromSuper, fromCurrent) == null;
                int i10 = b.f32629b[resultB.ordinal()];
                if (i10 == 1) {
                    if (z10) {
                        lVarA.add(fromSuper);
                    }
                    arrayList.add(fromSuper);
                } else if (i10 == 2) {
                    if (z10) {
                        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                        lVar.d(fromSuper, fromCurrent);
                    }
                    arrayList.add(fromSuper);
                }
            }
            lVar.c(fromCurrent, lVarA);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            o predicate = new o(((CallableMemberDescriptor) linkedHashSet.iterator().next()).e());
            Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (!((Boolean) predicate.invoke(it3.next())).booleanValue()) {
                        LinkedList<CallableMemberDescriptor> descriptors = new LinkedList(linkedHashSet);
                        while (!descriptors.isEmpty()) {
                            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
                            descriptors.isEmpty();
                            CallableMemberDescriptor callableMemberDescriptor = null;
                            for (CallableMemberDescriptor callableMemberDescriptor2 : descriptors) {
                                if (callableMemberDescriptor == null || ((numB = C3376n.b(callableMemberDescriptor.getVisibility(), callableMemberDescriptor2.getVisibility())) != null && numB.intValue() < 0)) {
                                    callableMemberDescriptor = callableMemberDescriptor2;
                                }
                            }
                            Intrinsics.c(callableMemberDescriptor);
                            f(i(callableMemberDescriptor, descriptors, new r(), new s(lVar, callableMemberDescriptor)), interfaceC3364b, lVar);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            f(Collections.singleton((CallableMemberDescriptor) it4.next()), interfaceC3364b, lVar);
        }
    }

    @NotNull
    public final OverrideCompatibilityInfo n(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, @Nullable InterfaceC3364b interfaceC3364b) {
        if (aVar == null) {
            a(19);
            throw null;
        }
        if (aVar2 != null) {
            return o(aVar, aVar2, interfaceC3364b, false);
        }
        a(20);
        throw null;
    }

    @NotNull
    public final OverrideCompatibilityInfo o(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, @Nullable InterfaceC3364b interfaceC3364b, boolean z10) {
        if (aVar == null) {
            a(22);
            throw null;
        }
        if (aVar2 == null) {
            a(23);
            throw null;
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoP = p(z10, aVar, aVar2);
        boolean z11 = overrideCompatibilityInfoP.b() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        List<ExternalOverridabilityCondition> list = f32618e;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : list) {
            if (externalOverridabilityCondition.b() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY && (!z11 || externalOverridabilityCondition.b() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
                int i10 = b.f32628a[externalOverridabilityCondition.a(aVar, aVar2, interfaceC3364b).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    return OverrideCompatibilityInfo.c("External condition");
                }
            }
        }
        if (!z11) {
            return overrideCompatibilityInfoP;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : list) {
            if (externalOverridabilityCondition2.b() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                int i11 = b.f32628a[externalOverridabilityCondition2.a(aVar, aVar2, interfaceC3364b).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    return OverrideCompatibilityInfo.c("External condition");
                }
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfo = OverrideCompatibilityInfo.f32625c;
        if (overrideCompatibilityInfo != null) {
            return overrideCompatibilityInfo;
        }
        OverrideCompatibilityInfo.a(0);
        throw null;
    }

    @NotNull
    public final OverrideCompatibilityInfo p(boolean z10, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(28);
            throw null;
        }
        if (aVar2 == null) {
            a(29);
            throw null;
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoK = k(aVar, aVar2);
        if (overrideCompatibilityInfoK != null) {
            return overrideCompatibilityInfoK;
        }
        ArrayList arrayListD = d(aVar);
        ArrayList arrayListD2 = d(aVar2);
        List<Y> typeParameters = aVar.getTypeParameters();
        List<Y> typeParameters2 = aVar2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i10 = 0; i10 < arrayListD.size(); i10++) {
                if (!e.f32754a.b((P) arrayListD.get(i10), (P) arrayListD2.get(i10))) {
                    return OverrideCompatibilityInfo.c("Type parameter number mismatch");
                }
            }
            return new OverrideCompatibilityInfo(OverrideCompatibilityInfo.Result.CONFLICT, "Type parameter number mismatch");
        }
        TypeCheckerState state = g(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            Y y10 = typeParameters.get(i11);
            Y y11 = typeParameters2.get(i11);
            if (y10 == null) {
                a(47);
                throw null;
            }
            if (y11 == null) {
                a(48);
                throw null;
            }
            List<P> upperBounds = y10.getUpperBounds();
            ArrayList arrayList = new ArrayList(y11.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (P p10 : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(p10, (P) listIterator.next(), state));
                    listIterator.remove();
                }
            }
            return OverrideCompatibilityInfo.c("Type parameter bounds mismatch");
        }
        for (int i12 = 0; i12 < arrayListD.size(); i12++) {
            if (!b((P) arrayListD.get(i12), (P) arrayListD2.get(i12), state)) {
                return OverrideCompatibilityInfo.c("Value parameter type mismatch");
            }
        }
        if ((aVar instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e) && (aVar2 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e) && ((p174kotlin.reflect.jvm.internal.impl.descriptors.e) aVar).isSuspend() != ((p174kotlin.reflect.jvm.internal.impl.descriptors.e) aVar2).isSuspend()) {
            return new OverrideCompatibilityInfo(OverrideCompatibilityInfo.Result.CONFLICT, "Incompatible suspendability");
        }
        if (z10) {
            P returnType = aVar.getReturnType();
            P returnType2 = aVar2.getReturnType();
            if (returnType != null && returnType2 != null && (!A.d(returnType2) || !A.d(returnType))) {
                C3050h c3050h = C3050h.f32803a;
                F0 subType = returnType2.P0();
                F0 superType = returnType.P0();
                c3050h.getClass();
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(subType, "subType");
                Intrinsics.checkNotNullParameter(superType, "superType");
                if (!C3050h.i(c3050h, state, subType, superType)) {
                    return new OverrideCompatibilityInfo(OverrideCompatibilityInfo.Result.CONFLICT, "Return type mismatch");
                }
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfo = OverrideCompatibilityInfo.f32625c;
        if (overrideCompatibilityInfo != null) {
            return overrideCompatibilityInfo;
        }
        OverrideCompatibilityInfo.a(0);
        throw null;
    }
}
