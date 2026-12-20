package J5;

import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.Logger;
import io.flutter.Build;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p316te.C3308v;
import p316te.C3317z0;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static v5 f3779a;

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 7 || i10 == 10) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 10) ? 2 : 3];
        switch (i10) {
            case 1:
            case 3:
            case 18:
            case 20:
                objArr[0] = "supertype";
                break;
            case 2:
            case 17:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            default:
                objArr[0] = "subtype";
                break;
            case 4:
                objArr[0] = "typeCheckingProcedureCallbacks";
                break;
            case 5:
            case 8:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[0] = "parameter";
                break;
            case 6:
            case 9:
                objArr[0] = "argument";
                break;
            case 7:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            case 11:
                objArr[0] = "type1";
                break;
            case 12:
                objArr[0] = "type2";
                break;
            case 13:
                objArr[0] = "typeParameter";
                break;
            case 14:
                objArr[0] = "typeArgument";
                break;
            case 15:
                objArr[0] = "typeParameterVariance";
                break;
            case 16:
                objArr[0] = "typeArgumentVariance";
                break;
            case 21:
                objArr[0] = "subtypeArgumentProjection";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "supertypeArgumentProjection";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getOutType";
        } else if (i10 != 10) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
        } else {
            objArr[1] = "getInType";
        }
        switch (i10) {
            case 5:
            case 6:
                objArr[2] = "getOutType";
                break;
            case 7:
            case 10:
                break;
            case 8:
            case 9:
                objArr[2] = "getInType";
                break;
            case 11:
            case 12:
                objArr[2] = "equalTypes";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "getEffectiveProjectionKind";
                break;
            case 17:
            case 18:
                objArr[2] = "isSubtypeOf";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
                objArr[2] = "checkSubtypeForTheSameConstructor";
                break;
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[2] = "capture";
                break;
            default:
                objArr[2] = "findCorrespondingSupertype";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 10) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(Long l9) {
        if (l9 == null) {
            Logger.v("e", "Method isTimeExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l9.longValue() - System.currentTimeMillis() >= 0) {
                Logger.i("e", "isSpExpire false.");
                return false;
            }
            Logger.i("e", "isSpExpire true.");
            return true;
        } catch (NumberFormatException unused) {
            Logger.v("e", "isSpExpire spValue NumberFormatException.");
        }
    }

    public static boolean c(Long l9) {
        if (l9 == null) {
            Logger.v("e", "Method isTimeWillExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l9.longValue() - (System.currentTimeMillis() + 300000) >= 0) {
                Logger.v("e", "isSpExpire false.");
                return false;
            }
        } catch (NumberFormatException unused) {
            Logger.v("e", "isSpExpire spValue NumberFormatException.");
        }
        return true;
    }

    public static final int d(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 >= i11) {
                return i11;
            }
            int i13 = i11 % i12;
            if (i13 < 0) {
                i13 += i12;
            }
            int i14 = i10 % i12;
            if (i14 < 0) {
                i14 += i12;
            }
            int i15 = (i13 - i14) % i12;
            if (i15 < 0) {
                i15 += i12;
            }
            return i11 - i15;
        }
        if (i12 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i10 <= i11) {
            return i11;
        }
        int i16 = -i12;
        int i17 = i10 % i16;
        if (i17 < 0) {
            i17 += i16;
        }
        int i18 = i11 % i16;
        if (i18 < 0) {
            i18 += i16;
        }
        int i19 = (i17 - i18) % i16;
        if (i19 < 0) {
            i19 += i16;
        }
        return i11 + i19;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    public static final boolean e(p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        InterfaceC3366d interfaceC3366dQ;
        p394yd.Y y10;
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ2 = p10.M0().q();
        if (interfaceC3366dQ2 == null) {
            interfaceC3366dQ = p10.M0().q();
            if (interfaceC3366dQ instanceof p394yd.Y) {
                y10 = (p394yd.Y) interfaceC3366dQ;
            } else {
                y10 = null;
            }
            if (y10 == null || !e(p141ie.d.f(y10))) {
                return false;
            }
        } else if (Td.j.b(interfaceC3366dQ2)) {
            Intrinsics.checkNotNullParameter(interfaceC3366dQ2, "<this>");
            if (!Td.j.f(interfaceC3366dQ2) || Wd.e.g((InterfaceC3364b) interfaceC3366dQ2).equals(p378xd.p.f37452h)) {
                if (!Td.j.h(p10)) {
                    interfaceC3366dQ = p10.M0().q();
                    if (interfaceC3366dQ instanceof p394yd.Y) {
                        y10 = (p394yd.Y) interfaceC3366dQ;
                    } else {
                        y10 = null;
                    }
                    if (y10 == null) {
                    }
                    return false;
                }
            }
        } else if (!Td.j.h(p10)) {
            interfaceC3366dQ = p10.M0().q();
            if (interfaceC3366dQ instanceof p394yd.Y) {
                y10 = (p394yd.Y) interfaceC3366dQ;
            } else {
                y10 = null;
            }
            if (y10 == null) {
            }
            return false;
        }
        return true;
    }

    public static final Object f(p395ye.y yVar, boolean z10, p395ye.y yVar2, Function2 function2) throws Throwable {
        Object c3308v;
        Object objX;
        try {
            if (function2 instanceof p077ed.a) {
                p174kotlin.jvm.internal.P.e(2, function2);
                c3308v = function2.invoke(yVar2, yVar);
            } else {
                c3308v = p061dd.a.c(function2, yVar2, yVar);
            }
        } catch (p316te.S e10) {
            Throwable th = e10.f36266a;
            yVar.W(new C3308v(th, false, 2, null));
            throw th;
        } catch (Throwable th2) {
            c3308v = new C3308v(th2, false, 2, null);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (c3308v == coroutineSingletons || (objX = yVar.X(c3308v)) == C3317z0.f36373b) {
            return coroutineSingletons;
        }
        yVar.t0();
        if (!(objX instanceof C3308v)) {
            return C3317z0.a(objX);
        }
        if (!z10) {
            Throwable th3 = ((C3308v) objX).f36350a;
            if ((th3 instanceof p316te.S0) && ((p316te.S0) th3).f36267a == yVar) {
                if (c3308v instanceof C3308v) {
                    throw ((C3308v) c3308v).f36350a;
                }
                return c3308v;
            }
        }
        throw ((C3308v) objX).f36350a;
    }

    public static Kd.a g(TypeUsage typeUsage, boolean z10, boolean z11, Jd.f0 f0Var, int i10) {
        boolean z12 = (i10 & 1) != 0 ? false : z10;
        boolean z13 = (i10 & 2) != 0 ? false : z11;
        if ((i10 & 4) != 0) {
            f0Var = null;
        }
        Intrinsics.checkNotNullParameter(typeUsage, "<this>");
        return new Kd.a(typeUsage, null, z13, z12, f0Var != null ? p174kotlin.collections.M.b(f0Var) : null, null, 34, null);
    }

    public static synchronized n5 h() {
        n5 n5Var;
        C0696b5 c0696b5 = new C0696b5();
        c0696b5.f3527a = "vision-common";
        c0696b5.f3528b = true;
        byte b10 = (byte) (c0696b5.f3530d | 1);
        c0696b5.f3529c = 1;
        c0696b5.f3530d = (byte) (b10 | 2);
        C0717e5 c0717e5A = c0696b5.a();
        synchronized (w5.class) {
            try {
                if (f3779a == null) {
                    f3779a = new v5(null);
                }
                n5Var = (n5) f3779a.get(c0717e5A);
            } catch (Throwable th) {
                throw th;
            }
        }
        return n5Var;
        return n5Var;
    }
}
