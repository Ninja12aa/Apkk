package p174kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Bd.AbstractC0555x;
import Bd.C0543k;
import Bd.Q;
import Ld.a;
import Td.h;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.T;
import p409zd.g;

/* JADX INFO: compiled from: JavaClassConstructorDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends C0543k implements a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Boolean f31661F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Boolean f31662G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull InterfaceC3364b interfaceC3364b, @Nullable b bVar, @NotNull g gVar, boolean z10, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T t10) {
        super(interfaceC3364b, bVar, gVar, z10, kind, t10);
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
        this.f31661F = null;
        this.f31662G = null;
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static b X0(@NotNull InterfaceC3364b interfaceC3364b, @NotNull g gVar, boolean z10, @NotNull a aVar) {
        if (interfaceC3364b == null) {
            H(4);
            throw null;
        }
        if (gVar == null) {
            H(5);
            throw null;
        }
        if (aVar != null) {
            return new b(interfaceC3364b, null, gVar, z10, CallableMemberDescriptor.Kind.DECLARATION, aVar);
        }
        H(6);
        throw null;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean G() {
        return this.f31662G.booleanValue();
    }

    @Override // Bd.C0543k, Bd.AbstractC0555x
    @NotNull
    public final /* bridge */ /* synthetic */ AbstractC0555x K0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable e eVar, @NotNull g gVar, @Nullable f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T t10) {
        return Y0(interfaceC3369g, eVar, kind, gVar, t10);
    }

    @Override // Bd.AbstractC0555x
    public final void Q0(boolean z10) {
        this.f31661F = Boolean.valueOf(z10);
    }

    @Override // Bd.AbstractC0555x
    public final void R0(boolean z10) {
        this.f31662G = Boolean.valueOf(z10);
    }

    @Override // Bd.C0543k
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final /* bridge */ /* synthetic */ C0543k K0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable e eVar, @NotNull g gVar, @Nullable f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T t10) {
        return Y0(interfaceC3369g, eVar, kind, gVar, t10);
    }

    @NotNull
    public final b Y0(@NotNull InterfaceC3369g interfaceC3369g, @Nullable e eVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull g gVar, @NotNull T t10) {
        if (interfaceC3369g == null) {
            H(7);
            throw null;
        }
        if (kind == null) {
            H(8);
            throw null;
        }
        if (gVar == null) {
            H(9);
            throw null;
        }
        if (t10 == null) {
            H(10);
            throw null;
        }
        if (kind != CallableMemberDescriptor.Kind.DECLARATION && kind != CallableMemberDescriptor.Kind.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC3369g + "\nkind: " + kind);
        }
        b bVar = new b((InterfaceC3364b) interfaceC3369g, (b) eVar, gVar, this.f768E, kind, t10);
        Boolean bool = this.f31661F;
        bool.getClass();
        bVar.f31661F = bool;
        Boolean bool2 = this.f31662G;
        bool2.getClass();
        bVar.f31662G = bool2;
        return bVar;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    @NotNull
    public final a n0(@Nullable P p10, @NotNull ArrayList arrayList, @NotNull P p11, @Nullable Pair pair) {
        Q qH;
        b bVarY0 = Y0(e(), null, f(), getAnnotations(), j());
        if (p10 == null) {
            qH = null;
        } else {
            g.f38359k3.getClass();
            qH = h.h(bVarY0, p10, g.a.f38361b);
        }
        bVarY0.N0(qH, this.f808j, EmptyList.f31207a, getTypeParameters(), g.a(arrayList, h(), bVarY0), p11, l(), getVisibility());
        if (pair != null) {
            bVarY0.P0((p174kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0393a) pair.f31174a, pair.f31175b);
        }
        return bVarY0;
    }
}
