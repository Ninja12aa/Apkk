package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p394yd.AbstractC3374l;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: SimpleFunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class S extends AbstractC0555x implements p174kotlin.reflect.jvm.internal.impl.descriptors.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(@NotNull InterfaceC3369g interfaceC3369g, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, @NotNull p409zd.g gVar2, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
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
        if (t10 != null) {
        } else {
            H(4);
            throw null;
        }
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = Constants.NAME;
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static S U0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull zd.g.a.C0515a c0515a, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        if (interfaceC3369g == null) {
            H(5);
            throw null;
        }
        if (c0515a == null) {
            H(6);
            throw null;
        }
        if (fVar == null) {
            H(7);
            throw null;
        }
        if (kind == null) {
            H(8);
            throw null;
        }
        if (t10 != null) {
            return new S(interfaceC3369g, null, c0515a, fVar, kind, t10);
        }
        H(9);
        throw null;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e
    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.e.a<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> D0() {
        return O0(TypeSubstitutor.f32732b);
    }

    @Override // Bd.AbstractC0555x
    @NotNull
    public AbstractC0555x K0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, @NotNull p409zd.g gVar, @Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        if (interfaceC3369g == null) {
            H(25);
            throw null;
        }
        if (kind == null) {
            H(26);
            throw null;
        }
        if (gVar == null) {
            H(27);
            throw null;
        }
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar2 = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVar;
        if (fVar == null) {
            fVar = getName();
        }
        return new S(interfaceC3369g, gVar2, gVar, fVar, kind, t10);
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public p174kotlin.reflect.jvm.internal.impl.descriptors.g Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        return (p174kotlin.reflect.jvm.internal.impl.descriptors.g) super.Y(interfaceC3364b, modality, abstractC3374l, kind);
    }

    @Override // Bd.AbstractC0555x, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.g G0() {
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) super.G0();
        if (gVar != null) {
            return gVar;
        }
        H(24);
        throw null;
    }

    @Override // Bd.AbstractC0555x
    @NotNull
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final S N0(@Nullable Q q10, @Nullable p394yd.P p10, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p11, @Nullable Modality modality, @NotNull AbstractC3377o abstractC3377o) {
        if (list == null) {
            H(14);
            throw null;
        }
        if (list2 == null) {
            H(15);
            throw null;
        }
        if (list3 == null) {
            H(16);
            throw null;
        }
        if (abstractC3377o != null) {
            return X0(q10, p10, list, list2, list3, p11, modality, abstractC3377o, null);
        }
        H(17);
        throw null;
    }

    @NotNull
    public S X0(@Nullable Q q10, @Nullable p394yd.P p10, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p11, @Nullable Modality modality, @NotNull AbstractC3377o abstractC3377o, @Nullable Map map) {
        if (list == null) {
            H(19);
            throw null;
        }
        if (list2 == null) {
            H(20);
            throw null;
        }
        if (list3 == null) {
            H(21);
            throw null;
        }
        if (abstractC3377o == null) {
            H(22);
            throw null;
        }
        super.N0(q10, p10, list, list2, list3, p11, modality, abstractC3377o);
        if (map != null && !map.isEmpty()) {
            this.f802D = new LinkedHashMap(map);
        }
        return this;
    }
}
