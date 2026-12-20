package Bd;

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

/* JADX INFO: compiled from: PropertyGetterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class O extends M implements p394yd.N {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p174kotlin.reflect.jvm.internal.impl.types.P f704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final p394yd.N f705n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public O(@NotNull p394yd.M m10, @NotNull p409zd.g gVar, @NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, boolean z10, boolean z11, boolean z12, @NotNull CallableMemberDescriptor.Kind kind, @Nullable p394yd.N n10, @NotNull p394yd.T t10) {
        p394yd.N n11;
        O o10;
        super(modality, abstractC3377o, m10, gVar, p174kotlin.reflect.jvm.internal.impl.name.f.l("<get-" + m10.getName() + ">"), z10, z11, z12, kind, t10);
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
        if (n10 != null) {
            o10 = this;
            n11 = n10;
        } else {
            n11 = this;
            o10 = n11;
        }
        o10.f705n = n11;
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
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
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Bd.M, Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final p394yd.N G0() {
        p394yd.N n10 = this.f705n;
        if (n10 != null) {
            return n10;
        }
        H(8);
        throw null;
    }

    public final void M0(p174kotlin.reflect.jvm.internal.impl.types.P p10) {
        if (p10 == null) {
            p10 = B0().getType();
        }
        this.f704m = p10;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final p174kotlin.reflect.jvm.internal.impl.types.P getReturnType() {
        return this.f704m;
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

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final Collection<? extends p394yd.N> q() {
        return K0(true);
    }

    @Override // p394yd.InterfaceC3369g
    public final <R, D> R x(InterfaceC3371i<R, D> interfaceC3371i, D d10) {
        return (R) interfaceC3371i.e(this, d10);
    }
}
