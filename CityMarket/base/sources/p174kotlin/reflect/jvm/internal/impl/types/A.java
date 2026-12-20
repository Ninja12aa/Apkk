package p174kotlin.reflect.jvm.internal.impl.types;

import Bd.X;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.g;
import p141ie.d;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.T;
import p394yd.Y;

/* JADX INFO: compiled from: DescriptorSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class A {
    public static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final P b(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        if (p10 instanceof E0) {
            return ((E0) p10).H();
        }
        return null;
    }

    @NotNull
    public static final F0 c(@NotNull F0 f10, @NotNull P origin) {
        Intrinsics.checkNotNullParameter(f10, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return g(f10, b(origin));
    }

    public static final boolean d(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        F0 f0P0 = p10.P0();
        return (f0P0 instanceof g) || ((f0P0 instanceof G) && (((G) f0P0).T0() instanceof g));
    }

    @NotNull
    public static TypeSubstitutor e(@NotNull List list, @NotNull z0 z0Var, @NotNull InterfaceC3369g interfaceC3369g, @NotNull ArrayList arrayList) {
        if (z0Var == null) {
            a(1);
            throw null;
        }
        if (interfaceC3369g == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        TypeSubstitutor typeSubstitutorF = f(list, z0Var, interfaceC3369g, arrayList, null);
        if (typeSubstitutorF != null) {
            return typeSubstitutorF;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c9  */
    @Nullable
    public static TypeSubstitutor f(@NotNull List list, @NotNull z0 z0Var, @NotNull InterfaceC3369g interfaceC3369g, @NotNull ArrayList arrayList, @Nullable boolean[] zArr) {
        TypeSubstitutor typeSubstitutor;
        if (z0Var == null) {
            a(6);
            throw null;
        }
        if (interfaceC3369g == null) {
            a(7);
            throw null;
        }
        if (arrayList == null) {
            a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Y y10 = (Y) it.next();
            X xM0 = X.M0(interfaceC3369g, y10.getAnnotations(), y10.F(), y10.o(), y10.getName(), i10, T.f38018a, y10.h0());
            map.put(y10.k(), new y0(xM0.u()));
            map2.put(y10, xM0);
            arrayList.add(xM0);
            i10++;
        }
        r0.a aVar = r0.f32832b;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        q0 q0VarB = r0.a.b(aVar, map);
        TypeSubstitutor typeSubstitutorF = TypeSubstitutor.f(z0Var, q0VarB);
        TypeSubstitutor typeSubstitutorF2 = TypeSubstitutor.f(new A0(z0Var), q0VarB);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Y y11 = (Y) it2.next();
            X x10 = (X) map2.get(y11);
            for (P p10 : y11.getUpperBounds()) {
                InterfaceC3366d interfaceC3366dQ = p10.M0().q();
                if (interfaceC3366dQ instanceof Y) {
                    Y typeParameter = (Y) interfaceC3366dQ;
                    Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
                    if (d.h(typeParameter, null, 6)) {
                        typeSubstitutor = typeSubstitutorF;
                    } else {
                        typeSubstitutor = typeSubstitutorF2;
                    }
                } else {
                    typeSubstitutor = typeSubstitutorF2;
                }
                P pJ = typeSubstitutor.j(Variance.OUT_VARIANCE, p10);
                if (pJ == null) {
                    return null;
                }
                if (pJ != p10 && zArr != null) {
                    zArr[0] = true;
                }
                if (x10.f722m) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + x10.O0());
                }
                if (!d(pJ)) {
                    x10.f721l.add(pJ);
                }
            }
            if (x10.f722m) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + x10.O0());
            }
            x10.f722m = true;
        }
        return typeSubstitutorF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final F0 g(@NotNull F0 f10, @Nullable P p10) {
        Intrinsics.checkNotNullParameter(f10, "<this>");
        if (f10 instanceof E0) {
            return g(((E0) f10).G0(), p10);
        }
        if (p10 == null || p10.equals(f10)) {
            return f10;
        }
        if (f10 instanceof Y) {
            return new C3038b0((Y) f10, p10);
        }
        if (f10 instanceof G) {
            return new I((G) f10, p10);
        }
        throw new NoWhenBranchMatchedException();
    }
}
