package Bd;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p394yd.AbstractC3374l;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;

/* JADX INFO: renamed from: Bd.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassConstructorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0543k extends AbstractC0555x implements p174kotlin.reflect.jvm.internal.impl.descriptors.b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f768E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0543k(@NotNull InterfaceC3364b interfaceC3364b, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.c cVar, @NotNull p409zd.g gVar, boolean z10, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        super(interfaceC3364b, cVar, gVar, p174kotlin.reflect.jvm.internal.impl.name.h.f32408f, kind, t10);
        if (interfaceC3364b == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (kind == null) {
            H(2);
            throw null;
        }
        if (t10 == null) {
            H(3);
            throw null;
        }
        this.f768E = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "overriddenDescriptors";
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.c
    public final boolean B() {
        return this.f768E;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.c
    @NotNull
    public final InterfaceC3364b C() {
        InterfaceC3364b interfaceC3364bE = e();
        if (interfaceC3364bE != null) {
            return interfaceC3364bE;
        }
        H(18);
        throw null;
    }

    @Override // Bd.AbstractC0555x
    @NotNull
    /* JADX INFO: renamed from: G0 */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.e Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        return (p174kotlin.reflect.jvm.internal.impl.descriptors.b) super.Y(interfaceC3364b, modality, abstractC3374l, kind);
    }

    @Override // Bd.AbstractC0555x
    @NotNull
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public C0543k K0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.e eVar, @NotNull p409zd.g gVar, @Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        if (interfaceC3369g == null) {
            H(23);
            throw null;
        }
        if (kind == null) {
            H(24);
            throw null;
        }
        if (gVar == null) {
            H(25);
            throw null;
        }
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind == kind2 || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            return new C0543k((InterfaceC3364b) interfaceC3369g, this, gVar, this.f768E, kind2, t10);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC3369g + "\nkind: " + kind);
    }

    @Override // Bd.AbstractC0548p, p394yd.InterfaceC3369g
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3364b e() {
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) super.e();
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        H(17);
        throw null;
    }

    public final void V0(@NotNull List list, @NotNull AbstractC3377o abstractC3377o) {
        if (list == null) {
            H(13);
            throw null;
        }
        if (abstractC3377o != null) {
            W0(list, abstractC3377o, e().v());
        } else {
            H(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void W0(@NotNull List list, @NotNull AbstractC3377o abstractC3377o, @NotNull List list2) {
        p394yd.P pJ0;
        List<p394yd.P> listEmptyList;
        if (list == null) {
            H(10);
            throw null;
        }
        if (abstractC3377o == null) {
            H(11);
            throw null;
        }
        if (list2 == null) {
            H(12);
            throw null;
        }
        InterfaceC3364b interfaceC3364bE = e();
        if (interfaceC3364bE.M()) {
            InterfaceC3369g interfaceC3369gE = interfaceC3364bE.e();
            if (interfaceC3369gE instanceof InterfaceC3364b) {
                pJ0 = ((InterfaceC3364b) interfaceC3369gE).J0();
            } else {
                pJ0 = null;
            }
        } else {
            pJ0 = null;
        }
        InterfaceC3364b interfaceC3364bE2 = e();
        if (interfaceC3364bE2.H0().isEmpty()) {
            listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                H(16);
                throw null;
            }
        } else {
            listEmptyList = interfaceC3364bE2.H0();
            if (listEmptyList == null) {
                H(15);
                throw null;
            }
        }
        N0(null, pJ0, listEmptyList, list2, list, null, Modality.FINAL, abstractC3377o);
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        return (p174kotlin.reflect.jvm.internal.impl.descriptors.b) super.Y(interfaceC3364b, modality, abstractC3374l, kind);
    }

    @Override // Bd.AbstractC0555x, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b G0() {
        p174kotlin.reflect.jvm.internal.impl.descriptors.b bVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.b) super.G0();
        if (bVar != null) {
            return bVar;
        }
        H(19);
        throw null;
    }

    @Override // Bd.AbstractC0555x, p394yd.V
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.b b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return (p174kotlin.reflect.jvm.internal.impl.descriptors.b) super.b(typeSubstitutor);
        }
        H(20);
        throw null;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.e> q() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        H(21);
        throw null;
    }

    @Override // Bd.AbstractC0555x, p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) interfaceC3371i.a(this, d10);
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void x0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection != null) {
            return;
        }
        H(22);
        throw null;
    }
}
