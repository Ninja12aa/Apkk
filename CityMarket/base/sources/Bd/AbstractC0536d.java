package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.AbstractC3377o;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3371i;
import p394yd.f0;

/* JADX INFO: renamed from: Bd.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0536d extends AbstractC0547o implements p394yd.P {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0536d(@NotNull p409zd.g gVar) {
        super(gVar, p174kotlin.reflect.jvm.internal.impl.name.h.f32407e);
        if (gVar != null) {
        } else {
            H(0);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0536d(@NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        super(gVar, fVar);
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (fVar != null) {
        } else {
            H(2);
            throw null;
        }
    }

    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = Constants.NAME;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean G() {
        return false;
    }

    @Override // Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.a G0() {
        return this;
    }

    @Override // Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3369g G0() {
        return this;
    }

    @Override // p394yd.V
    @Nullable
    public final AbstractC0536d b(@NotNull TypeSubstitutor typeSubstitutor) {
        p174kotlin.reflect.jvm.internal.impl.types.P pJ;
        if (typeSubstitutor == null) {
            H(3);
            throw null;
        }
        if (typeSubstitutor.f32733a.f()) {
            return this;
        }
        if (e() instanceof InterfaceC3364b) {
            pJ = typeSubstitutor.j(Variance.OUT_VARIANCE, getType());
        } else {
            pJ = typeSubstitutor.j(Variance.INVARIANT, getType());
        }
        if (pJ == null) {
            return null;
        }
        return pJ == getType() ? this : new Q(e(), new p014ae.j(pJ), getAnnotations());
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P f0() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        return getType();
    }

    @Override // p394yd.e0
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getType() {
        p174kotlin.reflect.jvm.internal.impl.types.P type = getValue().getType();
        if (type != null) {
            return type;
        }
        H(6);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.Y> getTypeParameters() {
        List<p394yd.Y> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        H(5);
        throw null;
    }

    @Override // p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        C3376n.i iVar = C3376n.f38047f;
        if (iVar != null) {
            return iVar;
        }
        H(9);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f0> h() {
        List<f0> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        H(7);
        throw null;
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final p394yd.T j() {
        yd.T.a aVar = p394yd.T.f38018a;
        if (aVar != null) {
            return aVar;
        }
        H(11);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P l0() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a, p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> q() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        H(8);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        StringBuilder builder = (StringBuilder) d10;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append(getName());
        return (R) Unit.f31176a;
    }
}
