package Bd;

import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: TypeParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class X extends AbstractC0541i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final Function1<p174kotlin.reflect.jvm.internal.impl.types.P, Void> f720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f722m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private X(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, boolean z10, @NotNull Variance variance, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, int i10, @NotNull p394yd.T t10, @Nullable Function1<p174kotlin.reflect.jvm.internal.impl.types.P, Void> function1, @NotNull p394yd.W w10, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        super(nVar, interfaceC3369g, gVar, fVar, variance, z10, i10, t10, w10);
        if (interfaceC3369g == null) {
            H(19);
            throw null;
        }
        if (gVar == null) {
            H(20);
            throw null;
        }
        if (variance == null) {
            H(21);
            throw null;
        }
        if (fVar == null) {
            H(22);
            throw null;
        }
        if (t10 == null) {
            H(23);
            throw null;
        }
        if (w10 == null) {
            H(24);
            throw null;
        }
        if (nVar == null) {
            H(25);
            throw null;
        }
        this.f721l = new ArrayList(1);
        this.f722m = false;
        this.f720k = function1;
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = Constants.NAME;
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = S0.f24292a;
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static X M0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, boolean z10, @NotNull Variance variance, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, int i10, @NotNull yd.T.a aVar, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        if (interfaceC3369g == null) {
            H(6);
            throw null;
        }
        if (gVar == null) {
            H(7);
            throw null;
        }
        if (variance == null) {
            H(8);
            throw null;
        }
        if (fVar == null) {
            H(9);
            throw null;
        }
        if (aVar == null) {
            H(10);
            throw null;
        }
        if (nVar == null) {
            H(11);
            throw null;
        }
        yd.W.a aVar2 = yd.W.a.f38020a;
        if (aVar2 != null) {
            return new X(interfaceC3369g, gVar, z10, variance, fVar, i10, aVar, null, aVar2, nVar);
        }
        H(17);
        throw null;
    }

    @NotNull
    public static X N0(@NotNull AbstractC0534b abstractC0534b, @NotNull zd.g.a.C0515a c0515a, @NotNull Variance variance, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, int i10, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        if (abstractC0534b == null) {
            H(0);
            throw null;
        }
        if (c0515a == null) {
            H(1);
            throw null;
        }
        if (variance == null) {
            H(2);
            throw null;
        }
        if (nVar == null) {
            H(4);
            throw null;
        }
        X xM0 = M0(abstractC0534b, c0515a, false, variance, fVar, i10, p394yd.T.f38018a, nVar);
        p174kotlin.reflect.jvm.internal.impl.types.Y yN = Wd.e.e(abstractC0534b).n();
        if (xM0.f722m) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + xM0.O0());
        }
        if (!p174kotlin.reflect.jvm.internal.impl.types.A.d(yN)) {
            xM0.f721l.add(yN);
        }
        if (!xM0.f722m) {
            xM0.f722m = true;
            return xM0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + xM0.O0());
    }

    @Override // Bd.AbstractC0541i
    public final void K0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        if (p10 == null) {
            H(27);
            throw null;
        }
        Function1<p174kotlin.reflect.jvm.internal.impl.types.P, Void> function1 = this.f720k;
        if (function1 == null) {
            return;
        }
        function1.invoke(p10);
    }

    @Override // Bd.AbstractC0541i
    @NotNull
    public final List<p174kotlin.reflect.jvm.internal.impl.types.P> L0() {
        if (!this.f722m) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + O0());
        }
        ArrayList arrayList = this.f721l;
        if (arrayList != null) {
            return arrayList;
        }
        H(28);
        throw null;
    }

    public final String O0() {
        return getName() + " declared in " + Td.i.g(e());
    }
}
