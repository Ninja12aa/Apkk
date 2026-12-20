package p093fe;

import Bd.C0543k;
import Bd.C0545m;
import Zd.l;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3370h;
import p394yd.T;
import p409zd.g;

/* JADX INFO: compiled from: ErrorClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends C0545m {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        i.f27419a.getClass();
        d dVar = i.f27420b;
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        EmptyList emptyList = EmptyList.f31207a;
        T.a aVar = T.f38018a;
        super(dVar, name, modality, classKind, emptyList, aVar, false, LockBasedStorageManager.f32657e);
        g.f38359k3.getClass();
        g.a.C0515a c0515a = g.a.f38361b;
        if (c0515a == null) {
            C0543k.H(5);
            throw null;
        }
        if (aVar == null) {
            C0543k.H(6);
            throw null;
        }
        C0543k c0543k = new C0543k(this, null, c0515a, true, CallableMemberDescriptor.Kind.DECLARATION, aVar);
        c0543k.V0(emptyList, C3376n.f38045d);
        Intrinsics.checkNotNullExpressionValue(c0543k, "apply(...)");
        f fVarB = i.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, c0543k.getName().f32399a, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        c0543k.f805g = new g(i.d(errorTypeKind, new String[0]), fVarB, errorTypeKind, null, false, new String[0], 24, null);
        K0(fVarB, M.b(c0543k), c0543k);
    }

    @Override // Bd.AbstractC0534b
    @NotNull
    /* JADX INFO: renamed from: G0 */
    public final InterfaceC3364b b(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this;
    }

    @Override // Bd.AbstractC0534b, Bd.E
    @NotNull
    public final l H(@NotNull z0 typeSubstitution, @NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return i.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, getName().f32399a, typeSubstitution.toString());
    }

    @Override // Bd.AbstractC0534b, p394yd.V
    public final InterfaceC3370h b(TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this;
    }

    @Override // Bd.C0545m
    @NotNull
    public final String toString() {
        String strC = getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return strC;
    }
}
