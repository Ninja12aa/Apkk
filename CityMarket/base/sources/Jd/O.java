package Jd;

import J5.w5;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.g0;

/* JADX INFO: loaded from: classes3.dex */
public class O implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f3931a;

    public O(W w10) {
        this.f3931a = w10;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [Bd.N, T] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Bd.N, T, java.lang.Object, kotlin.reflect.jvm.internal.impl.load.java.descriptors.e] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f name = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        p174kotlin.reflect.j<Object>[] jVarArr = W.f3938m;
        Intrinsics.checkNotNullParameter(name, "name");
        W w10 = this.f3931a;
        W w11 = w10.f3940c;
        if (w11 != null) {
            return w11.f3944g.invoke(name);
        }
        Md.n nVarC = w10.f3942e.invoke().c(name);
        if (nVarC == null || nVarC.A()) {
            return null;
        }
        p174kotlin.jvm.internal.I i10 = new p174kotlin.jvm.internal.I();
        boolean z10 = !nVarC.isFinal();
        Id.k kVar = w10.f3939b;
        Id.g gVarA = Id.h.a(kVar, nVarC);
        InterfaceC3369g interfaceC3369gQ = w10.q();
        Modality modality = Modality.FINAL;
        AbstractC3377o abstractC3377oA = p174kotlin.reflect.jvm.internal.impl.load.java.O.a(nVarC.getVisibility());
        p174kotlin.reflect.jvm.internal.impl.name.f name2 = nVarC.getName();
        Id.d dVar = kVar.f3236a;
        ?? R10 = p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.R0(interfaceC3369gQ, gVarA, modality, abstractC3377oA, z10, name2, dVar.f3211j.a(nVarC), nVarC.isFinal() && nVarC.I());
        Intrinsics.checkNotNullExpressionValue(R10, "create(...)");
        i10.f31220a = R10;
        R10.O0(null, null, null, null);
        p174kotlin.reflect.jvm.internal.impl.types.P pD = kVar.f3239d.d(nVarC.getType(), w5.g(TypeUsage.COMMON, false, false, null, 7));
        if ((p378xd.j.H(pD) || p378xd.j.E(pD, xd.p.a.f37499g)) && nVarC.isFinal()) {
            nVarC.I();
        }
        Bd.N n10 = (Bd.N) i10.f31220a;
        EmptyList emptyList = EmptyList.f31207a;
        n10.Q0(pD, emptyList, w10.p(), null, emptyList);
        InterfaceC3369g interfaceC3369gQ2 = w10.q();
        InterfaceC3364b interfaceC3364b = interfaceC3369gQ2 instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gQ2 : null;
        if (interfaceC3364b != null) {
            i10.f31220a = dVar.f3225x.a(interfaceC3364b, (Bd.N) i10.f31220a, kVar);
        }
        T t10 = i10.f31220a;
        g0 g0Var = (g0) t10;
        p174kotlin.reflect.jvm.internal.impl.types.P type = ((Bd.N) t10).getType();
        if (g0Var == null) {
            Td.i.a(66);
            throw null;
        }
        if (type == null) {
            Td.i.a(67);
            throw null;
        }
        int i11 = Td.i.f8218a;
        if (!g0Var.j0() && !p174kotlin.reflect.jvm.internal.impl.types.A.d(type)) {
            if (D0.b(type)) {
                ((Bd.N) i10.f31220a).K0(null, new K(w10, nVarC, i10));
            } else {
                p378xd.j jVarE = Wd.e.e(g0Var);
                if (p378xd.j.H(type)) {
                    ((Bd.N) i10.f31220a).K0(null, new K(w10, nVarC, i10));
                } else {
                    p174kotlin.reflect.jvm.internal.impl.types.checker.p pVar = p174kotlin.reflect.jvm.internal.impl.types.checker.e.f32754a;
                    if (pVar.b(jVarE.v(), type) || pVar.b(jVarE.k("Number").u(), type) || pVar.b(jVarE.e(), type) || p378xd.r.a(type)) {
                        ((Bd.N) i10.f31220a).K0(null, new K(w10, nVarC, i10));
                    }
                }
            }
        }
        p394yd.M m10 = (p394yd.M) i10.f31220a;
        ((Hd.k.a) dVar.f3208g).getClass();
        if (m10 != null) {
            return (p394yd.M) i10.f31220a;
        }
        Object[] objArr = new Object[3];
        switch (6) {
            case 1:
                objArr[0] = "member";
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                objArr[0] = "descriptor";
                break;
            case 3:
                objArr[0] = "element";
                break;
            case 5:
                objArr[0] = "field";
                break;
            case 7:
                objArr[0] = "javaClass";
                break;
            default:
                objArr[0] = "fqName";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
        switch (6) {
            case 1:
            case 2:
                objArr[2] = "recordMethod";
                break;
            case 3:
            case 4:
                objArr[2] = "recordConstructor";
                break;
            case 5:
            case 6:
                objArr[2] = "recordField";
                break;
            case 7:
            case 8:
                objArr[2] = "recordClass";
                break;
            default:
                objArr[2] = "getClassResolvedFromSource";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
