package Bd;

import com.medallia.digital.mobilesdk.S0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3371i;
import p394yd.f0;

/* JADX INFO: compiled from: PropertySetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class P extends M implements p394yd.O {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f0 f706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final p394yd.O f707n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public P(@NotNull p394yd.M m10, @NotNull p409zd.g gVar, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, boolean z10, boolean z11, boolean z12, @NotNull CallableMemberDescriptor.Kind kind, @Nullable p394yd.O o10, @NotNull p394yd.T t10) {
        p394yd.O o11;
        P p10;
        super(modality, abstractC3377o, m10, gVar, p174kotlin.reflect.jvm.internal.impl.name.f.l("<set-" + m10.getName() + ">"), z10, z11, z12, kind, t10);
        if (m10 == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (modality == null) {
            H(2);
            throw null;
        }
        if (abstractC3377o == null) {
            H(3);
            throw null;
        }
        if (kind == null) {
            H(4);
            throw null;
        }
        if (t10 == null) {
            H(5);
            throw null;
        }
        if (o10 != null) {
            p10 = this;
            o11 = o10;
        } else {
            o11 = this;
            p10 = o11;
        }
        p10.f707n = o11;
    }

    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = S0.f24292a;
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static Y L0(@NotNull P p10, @NotNull p174kotlin.reflect.jvm.internal.impl.types.P p11, @NotNull p409zd.g gVar) {
        if (p11 == null) {
            H(8);
            throw null;
        }
        if (gVar != null) {
            return new Y(p10, null, 0, gVar, p174kotlin.reflect.jvm.internal.impl.name.h.f32410h, p11, false, false, false, null, p394yd.T.f38018a);
        }
        H(9);
        throw null;
    }

    @Override // Bd.M, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final p394yd.O G0() {
        p394yd.O o10 = this.f707n;
        if (o10 != null) {
            return o10;
        }
        H(13);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        return Wd.e.e(this).x();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f0> h() {
        f0 f0Var = this.f706m;
        if (f0Var == null) {
            throw new IllegalStateException();
        }
        List<f0> listSingletonList = Collections.singletonList(f0Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        H(11);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<? extends p394yd.O> q() {
        return K0(false);
    }

    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) interfaceC3371i.c(this, d10);
    }
}
