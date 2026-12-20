package p378xd;

import Bd.I;
import Bd.O;
import Zd.l;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.Build;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.g;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p394yd.C;
import p394yd.C3375m;
import p394yd.C3379q;
import p394yd.D;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.J;
import p394yd.M;

/* JADX INFO: compiled from: KotlinBuiltIns.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f37423e = f.l("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f37424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<d> f37425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g<f, InterfaceC3364b> f37426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f37427d;

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class a implements Function0<Collection<J>> {
        public a() {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Collection<J> invoke() {
            j jVar = j.this;
            return Arrays.asList(jVar.l().N(p.f37456l), jVar.l().N(p.f37458n), jVar.l().N(p.f37459o), jVar.l().N(p.f37457m));
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class b implements Function0<d> {
        public b() {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final d invoke() {
            EnumMap enumMap = new EnumMap(PrimitiveType.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            PrimitiveType[] primitiveTypeArrValues = PrimitiveType.values();
            int length = primitiveTypeArrValues.length;
            int i10 = 0;
            while (true) {
                a aVar = null;
                if (i10 >= length) {
                    return new d(enumMap, map, map2, aVar);
                }
                PrimitiveType primitiveType = primitiveTypeArrValues[i10];
                String strC = primitiveType.getTypeName().c();
                f fVar = j.f37423e;
                j jVar = j.this;
                if (strC == null) {
                    jVar.getClass();
                    j.a(47);
                    throw null;
                }
                Y yU = jVar.k(strC).u();
                if (yU == null) {
                    j.a(48);
                    throw null;
                }
                String strC2 = primitiveType.getArrayTypeName().c();
                if (strC2 == null) {
                    j.a(47);
                    throw null;
                }
                Y yU2 = jVar.k(strC2).u();
                if (yU2 == null) {
                    j.a(48);
                    throw null;
                }
                enumMap.put(primitiveType, yU2);
                map.put(yU, yU2);
                map2.put(yU2, yU);
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class c implements Function1<f, InterfaceC3364b> {
        public c() {
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final InterfaceC3364b invoke(f fVar) {
            f fVar2 = fVar;
            I iL = j.this.l();
            p174kotlin.reflect.jvm.internal.impl.name.c cVar = p.f37456l;
            l lVarS = iL.N(cVar).s();
            if (lVarS == null) {
                j.a(11);
                throw null;
            }
            InterfaceC3366d interfaceC3366dF = ((Zd.a) lVarS).f(fVar2, NoLookupLocation.FROM_BUILTINS);
            if (interfaceC3366dF == null) {
                throw new AssertionError("Built-in class " + cVar.a(fVar2) + " is not found");
            }
            if (interfaceC3366dF instanceof InterfaceC3364b) {
                return (InterfaceC3364b) interfaceC3366dF;
            }
            throw new AssertionError("Must be a class descriptor " + fVar2 + ", but was " + interfaceC3366dF);
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<PrimitiveType, Y> f37431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<P, Y> f37432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<Y, Y> f37433c;

        private d(@NotNull Map<PrimitiveType, Y> map, @NotNull Map<P, Y> map2, @NotNull Map<Y, Y> map3) {
            if (map == null) {
                a(0);
                throw null;
            }
            if (map2 == null) {
                a(1);
                throw null;
            }
            if (map3 == null) {
                a(2);
                throw null;
            }
            this.f37431a = map;
            this.f37432b = map2;
            this.f37433c = map3;
        }

        public /* synthetic */ d(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        public static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    public j(@NotNull n nVar) {
        if (nVar == null) {
            a(0);
            throw null;
        }
        this.f37427d = nVar;
        nVar.e(new a());
        this.f37425b = nVar.e(new b());
        this.f37426c = nVar.h(new c());
    }

    public static boolean A(@NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g != null) {
            return Td.i.i(interfaceC3369g, p378xd.c.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean B(@NotNull P p10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (p10 == null) {
            a(97);
            throw null;
        }
        if (dVar != null) {
            return I(p10.M0(), dVar);
        }
        a(98);
        throw null;
    }

    public static boolean C(@NotNull P p10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (dVar != null) {
            return B(p10, dVar) && !p10.N0();
        }
        a(135);
        throw null;
    }

    public static boolean D(@NotNull e eVar) {
        if (eVar.G0().getAnnotations().M0(p.a.f37506n)) {
            return true;
        }
        if (!(eVar instanceof M)) {
            return false;
        }
        M m10 = (M) eVar;
        boolean zJ0 = m10.j0();
        O oC = m10.c();
        p394yd.O oG = m10.g();
        if (oC != null && D(oC)) {
            if (!zJ0) {
                return true;
            }
            if (oG != null && D(oG)) {
                return true;
            }
        }
        return false;
    }

    public static boolean E(@NotNull P p10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (dVar != null) {
            return !p10.N0() && B(p10, dVar);
        }
        a(106);
        throw null;
    }

    public static boolean F(@NotNull P p10) {
        if (p10 == null) {
            a(136);
            throw null;
        }
        if (p10 != null) {
            return B(p10, p.a.f37492c) && !D0.g(p10);
        }
        a(138);
        throw null;
    }

    public static boolean G(@NotNull P p10) {
        if (p10 != null) {
            InterfaceC3366d interfaceC3366dQ = p10.M0().q();
            return (interfaceC3366dQ == null || s(interfaceC3366dQ) == null) ? false : true;
        }
        a(91);
        throw null;
    }

    public static boolean H(@NotNull P p10) {
        if (p10 == null) {
            a(94);
            throw null;
        }
        if (!p10.N0()) {
            InterfaceC3366d interfaceC3366dQ = p10.M0().q();
            if (interfaceC3366dQ instanceof InterfaceC3364b) {
                InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3366dQ;
                if (interfaceC3364b == null) {
                    a(96);
                    throw null;
                }
                if (u(interfaceC3364b) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean I(@NotNull p0 p0Var, @NotNull p174kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (p0Var == null) {
            a(101);
            throw null;
        }
        if (dVar != null) {
            InterfaceC3366d interfaceC3366dQ = p0Var.q();
            return (interfaceC3366dQ instanceof InterfaceC3364b) && b((InterfaceC3364b) interfaceC3366dQ, dVar);
        }
        a(MlKitException.MODEL_HASH_MISMATCH);
        throw null;
    }

    public static boolean J(@NotNull InterfaceC3366d interfaceC3366d) {
        if (interfaceC3366d == null) {
            a(10);
            throw null;
        }
        for (InterfaceC3369g interfaceC3369gE = interfaceC3366d; interfaceC3369gE != null; interfaceC3369gE = interfaceC3369gE.e()) {
            if (interfaceC3369gE instanceof C) {
                return ((C) interfaceC3369gE).d().c(p.f37455k);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case AbstractActivityC2525f2.f24701q /* 60 */:
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                case 51:
                                case 52:
                                case 53:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case AbstractActivityC2525f2.f24701q /* 60 */:
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 37:
            case 38:
            case 39:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
            case 160:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 162:
                objArr[0] = S0.f24292a;
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 161:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i10 == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i10 == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i10 == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i10 == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i10 == 81 || i10 == 84) {
            objArr[1] = "getArrayType";
        } else if (i10 == 86) {
            objArr[1] = "getEnumType";
        } else if (i10 != 87) {
            switch (i10) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i10) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            objArr[1] = "getKType";
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case Build.API_LEVELS.API_33 /* 33 */:
                            objArr[1] = "getMutableIterable";
                            break;
                        case Build.API_LEVELS.API_34 /* 34 */:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case Build.API_LEVELS.API_36 /* 36 */:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            objArr[1] = "getMutableSet";
                            break;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case AbstractActivityC2525f2.f24701q /* 60 */:
                                            objArr[1] = "getLongType";
                                            break;
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case Build.API_LEVELS.API_33 /* 33 */:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 37:
            case 38:
            case 39:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case AbstractActivityC2525f2.f24701q /* 60 */:
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isCloneable";
                break;
            case 161:
                objArr[2] = "isDeprecated";
                break;
            case 162:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case Build.API_LEVELS.API_33 /* 33 */:
                        case Build.API_LEVELS.API_34 /* 34 */:
                        case 35:
                        case Build.API_LEVELS.API_36 /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case AbstractActivityC2525f2.f24701q /* 60 */:
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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

    public static boolean b(@NotNull InterfaceC3364b interfaceC3364b, @NotNull p174kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (interfaceC3364b == null) {
            a(103);
            throw null;
        }
        if (dVar != null) {
            return interfaceC3364b.getName().equals(dVar.f()) && dVar.equals(Td.i.g(interfaceC3364b));
        }
        a(104);
        throw null;
    }

    @Nullable
    public static PrimitiveType s(@NotNull InterfaceC3366d interfaceC3366d) {
        if (interfaceC3366d == null) {
            a(77);
            throw null;
        }
        if (p.a.f37493c0.contains(interfaceC3366d.getName())) {
            return (PrimitiveType) p.a.f37497e0.get(Td.i.g(interfaceC3366d));
        }
        return null;
    }

    @Nullable
    public static PrimitiveType u(@NotNull InterfaceC3364b interfaceC3364b) {
        if (interfaceC3364b == null) {
            a(76);
            throw null;
        }
        if (p.a.f37491b0.contains(interfaceC3364b.getName())) {
            return (PrimitiveType) p.a.f37495d0.get(Td.i.g(interfaceC3364b));
        }
        return null;
    }

    public static boolean y(@NotNull P p10) {
        if (p10 != null) {
            return B(p10, p.a.f37490b);
        }
        a(139);
        throw null;
    }

    public static boolean z(@NotNull P p10) {
        if (p10 != null) {
            return B(p10, p.a.f37500h);
        }
        a(88);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [Zc.l, java.lang.Object] */
    public final void c(boolean z10) {
        I i10 = new I(f37423e, this.f37427d, this, null);
        this.f37424a = i10;
        p378xd.b.f37415a.getClass();
        D providerForModuleContent = ((p378xd.b) xd.b.a.f37417b.getValue()).a(this.f37427d, this.f37424a, m(), q(), d(), z10);
        Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
        i10.f648h = providerForModuleContent;
        I i11 = this.f37424a;
        i11.G0(i11);
    }

    @NotNull
    public Ad.a d() {
        Ad.a.C0007a c0007a = Ad.a.C0007a.f182a;
        if (c0007a != null) {
            return c0007a;
        }
        a(3);
        throw null;
    }

    @NotNull
    public final Y e() {
        Y yU = k("Any").u();
        if (yU != null) {
            return yU;
        }
        a(51);
        throw null;
    }

    @NotNull
    public final P f(@NotNull P p10) {
        if (p10 == null) {
            a(68);
            throw null;
        }
        P pG = g(p10);
        if (pG != null) {
            return pG;
        }
        throw new IllegalStateException("not array: " + p10);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    @Nullable
    public final P g(@NotNull P p10) {
        p174kotlin.reflect.jvm.internal.impl.name.b arrayClassId;
        InterfaceC3364b interfaceC3364bA;
        Y yU;
        if (p10 == null) {
            a(70);
            throw null;
        }
        if (z(p10)) {
            if (p10.K0().size() != 1) {
                return null;
            }
            return p10.K0().get(0).getType();
        }
        F0 f0I = D0.i(p10, false);
        Y y10 = this.f37425b.invoke().f37433c.get(f0I);
        if (y10 != null) {
            return y10;
        }
        int i10 = Td.i.f8218a;
        InterfaceC3366d interfaceC3366dQ = f0I.M0().q();
        InterfaceC3385x interfaceC3385xE = interfaceC3366dQ == null ? null : Td.i.e(interfaceC3366dQ);
        if (interfaceC3385xE != null) {
            InterfaceC3366d interfaceC3366dQ2 = f0I.M0().q();
            if (interfaceC3366dQ2 == null) {
                yU = null;
            } else {
                r rVar = r.f37520a;
                f name = interfaceC3366dQ2.getName();
                rVar.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                if (r.f37524e.contains(name) && (arrayClassId = Wd.e.f(interfaceC3366dQ2)) != null) {
                    Intrinsics.checkNotNullParameter(arrayClassId, "arrayClassId");
                    p174kotlin.reflect.jvm.internal.impl.name.b bVar = r.f37522c.get(arrayClassId);
                    if (bVar == null || (interfaceC3364bA = C3379q.a(interfaceC3385xE, bVar)) == null) {
                        yU = null;
                    } else {
                        yU = interfaceC3364bA.u();
                    }
                } else {
                    yU = null;
                }
            }
            if (yU != null) {
                return yU;
            }
        }
        return null;
    }

    @NotNull
    public final Y h(@NotNull Variance variance, @NotNull P p10, @NotNull p409zd.g gVar) {
        if (variance == null) {
            a(78);
            throw null;
        }
        if (p10 == null) {
            a(79);
            throw null;
        }
        if (gVar == null) {
            a(80);
            throw null;
        }
        List listSingletonList = Collections.singletonList(new y0(variance, p10));
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Y yD = T.d(C3063v.f32841a.a(gVar), k("Array"), listSingletonList);
        if (yD != null) {
            return yD;
        }
        a(81);
        throw null;
    }

    @NotNull
    public final Y i(@NotNull Variance variance, @NotNull F0 f10) {
        if (variance == null) {
            a(82);
            throw null;
        }
        if (f10 != null) {
            p409zd.g.f38359k3.getClass();
            return h(variance, f10, zd.g.a.f38361b);
        }
        a(83);
        throw null;
    }

    @NotNull
    public final InterfaceC3364b j(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
        if (cVar == null) {
            a(12);
            throw null;
        }
        InterfaceC3364b interfaceC3364bB = C3375m.b(l(), cVar, NoLookupLocation.FROM_BUILTINS);
        if (interfaceC3364bB != null) {
            return interfaceC3364bB;
        }
        a(13);
        throw null;
    }

    @NotNull
    public final InterfaceC3364b k(@NotNull String str) {
        if (str == null) {
            a(14);
            throw null;
        }
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) ((LockBasedStorageManager.k) this.f37426c).invoke(f.j(str));
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        a(15);
        throw null;
    }

    @NotNull
    public final I l() {
        this.f37424a.getClass();
        I i10 = this.f37424a;
        if (i10 != null) {
            return i10;
        }
        a(7);
        throw null;
    }

    @NotNull
    public Iterable<Ad.b> m() {
        List listSingletonList = Collections.singletonList(new p174kotlin.reflect.jvm.internal.impl.builtins.functions.a(this.f37427d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    @NotNull
    public final Y n() {
        Y yP = p();
        if (yP != null) {
            return yP;
        }
        a(53);
        throw null;
    }

    @NotNull
    public final Y o() {
        Y yU = k("Nothing").u();
        if (yU != null) {
            return yU;
        }
        a(49);
        throw null;
    }

    @NotNull
    public final Y p() {
        Y yQ0 = e().Q0(true);
        if (yQ0 != null) {
            return yQ0;
        }
        a(52);
        throw null;
    }

    @NotNull
    public Ad.c q() {
        Ad.c.b bVar = Ad.c.b.f184a;
        if (bVar != null) {
            return bVar;
        }
        a(4);
        throw null;
    }

    @NotNull
    public final Y r(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(73);
            throw null;
        }
        Y y10 = this.f37425b.invoke().f37431a.get(primitiveType);
        if (y10 != null) {
            return y10;
        }
        a(74);
        throw null;
    }

    @NotNull
    public final Y t(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(54);
            throw null;
        }
        if (primitiveType == null) {
            a(16);
            throw null;
        }
        Y yU = k(primitiveType.getTypeName().c()).u();
        if (yU != null) {
            return yU;
        }
        a(55);
        throw null;
    }

    @NotNull
    public final Y v() {
        Y yU = k("String").u();
        if (yU != null) {
            return yU;
        }
        a(66);
        throw null;
    }

    @NotNull
    public final InterfaceC3364b w(int i10) {
        return j(p.f37450f.a(f.j(kotlin.reflect.jvm.internal.impl.builtins.functions.e.d.f31491c.f31487b + i10)));
    }

    @NotNull
    public final Y x() {
        Y yU = k("Unit").u();
        if (yU != null) {
            return yU;
        }
        a(65);
        throw null;
    }
}
