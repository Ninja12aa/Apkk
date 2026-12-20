package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3370h;
import p394yd.f0;
import p394yd.g0;

/* JADX INFO: compiled from: VariableDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 extends AbstractC0548p implements g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p174kotlin.reflect.jvm.internal.impl.types.P f734e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, @NotNull p394yd.T t10) {
        super(interfaceC3369g, gVar, fVar, t10);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (fVar == null) {
            H(2);
            throw null;
        }
        if (t10 == null) {
            H(3);
            throw null;
        }
        this.f734e = p10;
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
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Constants.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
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
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public boolean G() {
        return false;
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    public g0 G0() {
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC3370h b(TypeSubstitutor typeSubstitutor) {
        return b(typeSubstitutor);
    }

    public p394yd.P f0() {
        return null;
    }

    @NotNull
    public p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        p174kotlin.reflect.jvm.internal.impl.types.P type = getType();
        if (type != null) {
            return type;
        }
        H(10);
        throw null;
    }

    @Override // p394yd.e0
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getType() {
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = this.f734e;
        if (p10 != null) {
            return p10;
        }
        H(4);
        throw null;
    }

    @NotNull
    public List<p394yd.Y> getTypeParameters() {
        List<p394yd.Y> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        H(8);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f0> h() {
        List<f0> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        H(6);
        throw null;
    }

    public p394yd.P l0() {
        return null;
    }

    @NotNull
    public Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> q() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        H(7);
        throw null;
    }
}
