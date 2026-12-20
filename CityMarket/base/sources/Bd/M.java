package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p394yd.AbstractC3374l;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3370h;
import p394yd.InterfaceC3373k;

/* JADX INFO: compiled from: PropertyAccessorDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class M extends AbstractC0548p implements p174kotlin.reflect.jvm.internal.impl.descriptors.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Modality f668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p394yd.M f669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CallableMemberDescriptor.Kind f671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AbstractC3377o f672k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public p174kotlin.reflect.jvm.internal.impl.descriptors.e f673l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(@NotNull Modality modality, @NotNull AbstractC3377o abstractC3377o, @NotNull p394yd.M m10, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, boolean z10, boolean z11, boolean z12, CallableMemberDescriptor.Kind kind, @NotNull p394yd.T t10) {
        super(m10.e(), gVar, fVar, t10);
        if (modality == null) {
            H(0);
            throw null;
        }
        if (abstractC3377o == null) {
            H(1);
            throw null;
        }
        if (m10 == null) {
            H(2);
            throw null;
        }
        if (gVar == null) {
            H(3);
            throw null;
        }
        if (fVar == null) {
            H(4);
            throw null;
        }
        if (t10 == null) {
            H(5);
            throw null;
        }
        this.f673l = null;
        this.f668g = modality;
        this.f672k = abstractC3377o;
        this.f669h = m10;
        this.f666e = z10;
        this.f667f = z11;
        this.f670i = z12;
        this.f671j = kind;
    }

    public static /* synthetic */ void H(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = Constants.NAME;
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final p394yd.M B0() {
        p394yd.M m10 = this.f669h;
        if (m10 != null) {
            return m10;
        }
        H(13);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean C0() {
        return false;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean F0() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean G() {
        return false;
    }

    @Override // Bd.AbstractC0548p, Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    public abstract p174kotlin.reflect.jvm.internal.impl.descriptors.f G0();

    @NotNull
    public final ArrayList K0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        Iterator<? extends CallableMemberDescriptor> it = B0().q().iterator();
        while (it.hasNext()) {
            p394yd.M m10 = (p394yd.M) it.next();
            InterfaceC3373k interfaceC3373kC = z10 ? m10.c() : m10.g();
            if (interfaceC3373kC != null) {
                arrayList.add(interfaceC3373kC);
            }
        }
        return arrayList;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean L() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean P() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, CallableMemberDescriptor.Kind kind) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e, p394yd.V
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.e b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return this;
        }
        H(7);
        throw null;
    }

    @Override // p394yd.V
    @NotNull
    public final /* bridge */ /* synthetic */ InterfaceC3370h b(@NotNull TypeSubstitutor typeSubstitutor) {
        b(typeSubstitutor);
        return this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.descriptors.e e0() {
        return this.f673l;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind f() {
        CallableMemberDescriptor.Kind kind = this.f671j;
        if (kind != null) {
            return kind;
        }
        H(6);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P f0() {
        return B0().f0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.Y> getTypeParameters() {
        List<p394yd.Y> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        H(9);
        throw null;
    }

    @Override // p394yd.InterfaceC3373k
    @NotNull
    public final AbstractC3377o getVisibility() {
        AbstractC3377o abstractC3377o = this.f672k;
        if (abstractC3377o != null) {
            return abstractC3377o;
        }
        H(11);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final <V> V i0(p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a<V> interfaceC0393a) {
        return null;
    }

    @Override // p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return this.f667f;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isInfix() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isInline() {
        return this.f670i;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isOperator() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isSuspend() {
        return false;
    }

    @Override // p394yd.InterfaceC3383v
    @NotNull
    public final Modality l() {
        Modality modality = this.f668g;
        if (modality != null) {
            return modality;
        }
        H(10);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final p394yd.P l0() {
        return B0().l0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<p394yd.P> r0() {
        List<p394yd.P> listR0 = B0().r0();
        if (listR0 != null) {
            return listR0;
        }
        H(14);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean w0() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void x0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection != null) {
            return;
        }
        H(16);
        throw null;
    }
}
