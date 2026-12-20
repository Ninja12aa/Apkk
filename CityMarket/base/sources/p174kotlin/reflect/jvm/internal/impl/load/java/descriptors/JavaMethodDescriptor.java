package p174kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Bd.AbstractC0555x;
import Bd.Q;
import Bd.S;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p173ke.h;
import p173ke.s;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.text.Regex;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3369g;
import p394yd.P;
import p394yd.T;
import p394yd.f0;

/* JADX INFO: loaded from: classes3.dex */
public class JavaMethodDescriptor extends S implements p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final a f31657G = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final b f31658H = new b();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ParameterNamesStatus f31659E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f31660F;

    public enum ParameterNamesStatus {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        private static /* synthetic */ void $$$reportNull$$$0(int i10) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
        }

        ParameterNamesStatus(boolean z10, boolean z11) {
            this.isStable = z10;
            this.isSynthesized = z11;
        }

        @NotNull
        public static ParameterNamesStatus get(boolean z10, boolean z11) {
            ParameterNamesStatus parameterNamesStatus;
            if (z10) {
                parameterNamesStatus = z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                parameterNamesStatus = z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (parameterNamesStatus == null) {
                $$$reportNull$$$0(0);
            }
            return parameterNamesStatus;
        }
    }

    public static class a implements p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<f0> {
    }

    public static class b implements p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<Boolean> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaMethodDescriptor(@NotNull InterfaceC3369g interfaceC3369g, @Nullable g gVar, @NotNull p409zd.g gVar2, @NotNull f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T t10, boolean z10) {
        super(interfaceC3369g, gVar, gVar2, fVar, kind, t10);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar2 == null) {
            H(1);
            throw null;
        }
        if (fVar == null) {
            H(2);
            throw null;
        }
        if (kind == null) {
            H(3);
            throw null;
        }
        if (t10 == null) {
            H(4);
            throw null;
        }
        this.f31659E = null;
        this.f31660F = z10;
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = Constants.NAME;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static JavaMethodDescriptor Y0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull Id.g gVar, @NotNull f fVar, @NotNull Ld.a aVar, boolean z10) {
        if (interfaceC3369g == null) {
            H(5);
            throw null;
        }
        if (fVar == null) {
            H(7);
            throw null;
        }
        if (aVar != null) {
            return new JavaMethodDescriptor(interfaceC3369g, null, gVar, fVar, CallableMemberDescriptor.Kind.DECLARATION, aVar, z10);
        }
        H(8);
        throw null;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean G() {
        return this.f31659E.isSynthesized;
    }

    @Override // Bd.S, Bd.AbstractC0555x
    @NotNull
    public final AbstractC0555x K0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable e eVar, @NotNull p409zd.g gVar, @Nullable f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T t10) {
        if (interfaceC3369g == null) {
            H(14);
            throw null;
        }
        if (kind == null) {
            H(15);
            throw null;
        }
        if (gVar == null) {
            H(16);
            throw null;
        }
        g gVar2 = (g) eVar;
        if (fVar == null) {
            fVar = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(interfaceC3369g, gVar2, gVar, fVar, kind, t10, this.f31660F);
        ParameterNamesStatus parameterNamesStatus = this.f31659E;
        javaMethodDescriptor.Z0(parameterNamesStatus.isStable, parameterNamesStatus.isSynthesized);
        return javaMethodDescriptor;
    }

    @Override // Bd.S
    @NotNull
    public final S X0(@Nullable Q q10, @Nullable P p10, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p11, @Nullable Modality modality, @NotNull AbstractC3377o abstractC3377o, @Nullable Map map) {
        p173ke.g bVar;
        if (list == null) {
            H(9);
            throw null;
        }
        if (list2 == null) {
            H(10);
            throw null;
        }
        if (list3 == null) {
            H(11);
            throw null;
        }
        if (abstractC3377o == null) {
            H(12);
            throw null;
        }
        super.X0(q10, p10, list, list2, list3, p11, modality, abstractC3377o, map);
        s.f31139a.getClass();
        Intrinsics.checkNotNullParameter(this, "functionDescriptor");
        for (h hVar : s.f31140b) {
            hVar.getClass();
            Intrinsics.checkNotNullParameter(this, "functionDescriptor");
            f fVar = hVar.f31115a;
            if (fVar == null || Intrinsics.a(getName(), fVar)) {
                Regex regex = hVar.f31116b;
                if (regex != null) {
                    String strC = getName().c();
                    Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
                    if (!regex.c(strC)) {
                        continue;
                    }
                }
                Collection<f> collection = hVar.f31117c;
                if (collection == null || collection.contains(getName())) {
                    Intrinsics.checkNotNullParameter(this, "functionDescriptor");
                    for (p173ke.f fVar2 : hVar.f31119e) {
                        String strB = fVar2.b(this);
                        if (strB != null) {
                            bVar = new ke.g.b(strB);
                            this.f811m = bVar.f31112a;
                            return this;
                        }
                    }
                    String strInvoke = hVar.f31118d.invoke(this);
                    bVar = strInvoke != null ? new ke.g.b(strInvoke) : ke.g.c.f31114b;
                    this.f811m = bVar.f31112a;
                    return this;
                }
            }
        }
        bVar = ke.g.a.f31113b;
        this.f811m = bVar.f31112a;
        return this;
    }

    public final void Z0(boolean z10, boolean z11) {
        this.f31659E = ParameterNamesStatus.get(z10, z11);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a n0(@Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull ArrayList arrayList, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P p11, @Nullable Pair pair) {
        Q qH;
        ArrayList arrayListA = g.a(arrayList, h(), this);
        if (p10 == null) {
            qH = null;
        } else {
            p409zd.g.f38359k3.getClass();
            qH = Td.h.h(this, p10, zd.g.a.f38361b);
        }
        AbstractC0555x.a aVarO0 = O0(TypeSubstitutor.f32732b);
        aVarO0.f831g = arrayListA;
        aVarO0.f835k = p11;
        aVarO0.f833i = qH;
        aVarO0.f840p = true;
        aVarO0.f839o = true;
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) aVarO0.f848x.L0(aVarO0);
        if (pair != null) {
            javaMethodDescriptor.P0((p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a) pair.f31174a, pair.f31175b);
        }
        if (javaMethodDescriptor != null) {
            return javaMethodDescriptor;
        }
        H(21);
        throw null;
    }
}
