package p394yd;

import Bd.U;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: renamed from: yd.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C3376n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f38042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e f38043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final f f38044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final g f38045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final h f38046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final i f38047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final j f38048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final k f38049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final l f38050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Map<AbstractC3377o, Integer> f38051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f38052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f38053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f38054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    public static final c f38055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final p173ke.l f38056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final HashMap f38057p;

    /* JADX INFO: renamed from: yd.n$a */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class a implements p014ae.g {
        @Override // p014ae.g
        @NotNull
        public final P getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: yd.n$b */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class b implements p014ae.g {
        @Override // p014ae.g
        @NotNull
        public final P getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: yd.n$c */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class c implements p014ae.g {
        @Override // p014ae.g
        @NotNull
        public final P getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: yd.n$d */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class d extends AbstractC3374l {
        public d(i0 i0Var) {
            super(i0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r5v0, types: [yd.g, yd.k] */
        /* JADX WARN: Type inference failed for: r5v10, types: [yd.g] */
        /* JADX WARN: Type inference failed for: r5v6, types: [yd.g] */
        /* JADX WARN: Type inference failed for: r5v7, types: [yd.g] */
        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
            }
            if (Td.i.s(interfaceC3373k) && Td.i.f(interfaceC3369g) != U.f38019a) {
                return C3376n.d(interfaceC3373k, interfaceC3369g);
            }
            if (interfaceC3373k instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.c) {
                ((p174kotlin.reflect.jvm.internal.impl.descriptors.c) interfaceC3373k).e();
            }
            while (interfaceC3373k != 0) {
                interfaceC3373k = interfaceC3373k.e();
                if (((interfaceC3373k instanceof InterfaceC3364b) && !Td.i.l(interfaceC3373k)) || (interfaceC3373k instanceof C)) {
                    break;
                }
            }
            if (interfaceC3373k == 0) {
                return false;
            }
            while (interfaceC3369g != null) {
                if (interfaceC3373k == interfaceC3369g) {
                    return true;
                }
                if (interfaceC3369g instanceof C) {
                    return (interfaceC3373k instanceof C) && ((C) interfaceC3373k).d().equals(((C) interfaceC3369g).d()) && Td.i.d(interfaceC3369g).equals(Td.i.d(interfaceC3373k));
                }
                interfaceC3369g = interfaceC3369g.e();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: yd.n$e */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class e extends AbstractC3374l {
        public e(i0 i0Var) {
            super(i0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            InterfaceC3369g interfaceC3369gI;
            if (interfaceC3369g == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
            }
            if (C3376n.f38042a.c(bVar, interfaceC3373k, interfaceC3369g)) {
                if (bVar == C3376n.f38054m) {
                    return true;
                }
                if (bVar != C3376n.f38053l && (interfaceC3369gI = Td.i.i(interfaceC3373k, InterfaceC3364b.class, true)) != null && (bVar instanceof p014ae.i)) {
                    return ((p014ae.i) bVar).t().G0().equals(interfaceC3369gI.G0());
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: yd.n$f */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class f extends AbstractC3374l {
        public f(i0 i0Var) {
            super(i0Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
        
            if (p174kotlin.reflect.jvm.internal.impl.types.D.a(r0) == false) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p394yd.AbstractC3377o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean c(@org.jetbrains.annotations.Nullable p394yd.C3376n.b r7, @org.jetbrains.annotations.NotNull p394yd.InterfaceC3373k r8, @org.jetbrains.annotations.NotNull p394yd.InterfaceC3369g r9) {
            /*
                r6 = this;
                r0 = 0
                r1 = 1
                if (r9 == 0) goto L99
                java.lang.Class<yd.b> r2 = p394yd.InterfaceC3364b.class
                yd.g r3 = Td.i.i(r8, r2, r1)
                yd.b r3 = (p394yd.InterfaceC3364b) r3
                r4 = 0
                yd.g r9 = Td.i.i(r9, r2, r4)
                yd.b r9 = (p394yd.InterfaceC3364b) r9
                if (r9 != 0) goto L16
                return r4
            L16:
                if (r3 == 0) goto L35
                boolean r5 = Td.i.l(r3)
                if (r5 == 0) goto L35
                yd.g r3 = Td.i.i(r3, r2, r1)
                yd.b r3 = (p394yd.InterfaceC3364b) r3
                if (r3 == 0) goto L35
                kotlin.reflect.jvm.internal.impl.types.Y r5 = r9.u()
                yd.b r3 = r3.G0()
                boolean r3 = Td.i.r(r5, r3)
                if (r3 == 0) goto L35
                return r1
            L35:
                boolean r3 = r8 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
                if (r3 == 0) goto L41
                r3 = r8
                kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r3 = (p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor) r3
                kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r3 = Td.i.t(r3)
                goto L42
            L41:
                r3 = r8
            L42:
                yd.g r2 = Td.i.i(r3, r2, r1)
                yd.b r2 = (p394yd.InterfaceC3364b) r2
                if (r2 != 0) goto L4b
                return r4
            L4b:
                kotlin.reflect.jvm.internal.impl.types.Y r4 = r9.u()
                yd.b r2 = r2.G0()
                boolean r2 = Td.i.r(r4, r2)
                if (r2 == 0) goto L90
                yd.n$c r2 = p394yd.C3376n.f38055n
                if (r7 != r2) goto L5e
                goto L90
            L5e:
                boolean r2 = r3 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
                if (r2 != 0) goto L63
                goto L8b
            L63:
                boolean r2 = r3 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.c
                if (r2 == 0) goto L68
                goto L8b
            L68:
                yd.n$b r2 = p394yd.C3376n.f38054m
                if (r7 != r2) goto L6d
                goto L8b
            L6d:
                yd.n$a r2 = p394yd.C3376n.f38053l
                if (r7 == r2) goto L90
                if (r7 != 0) goto L74
                goto L90
            L74:
                boolean r2 = r7 instanceof p014ae.h
                if (r2 == 0) goto L8c
                r0 = r7
                ae.h r0 = (p014ae.h) r0
                kotlin.reflect.jvm.internal.impl.types.P r0 = r0.b()
                boolean r2 = Td.i.r(r0, r9)
                if (r2 != 0) goto L8b
                boolean r0 = p174kotlin.reflect.jvm.internal.impl.types.D.a(r0)
                if (r0 == 0) goto L90
            L8b:
                return r1
            L8c:
                r7.getType()
                throw r0
            L90:
                yd.g r9 = r9.e()
                boolean r7 = r6.c(r7, r8, r9)
                return r7
            L99:
                r7 = 3
                java.lang.Object[] r7 = new java.lang.Object[r7]
                r8 = 1
                r9 = 0
                r0 = 2
                java.lang.String r1 = "from"
                r7[r9] = r1
                java.lang.String r9 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3"
                r7[r8] = r9
                java.lang.String r8 = "isVisible"
                r7[r0] = r8
                java.lang.String r8 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r7 = java.lang.String.format(r8, r7)
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                r8.<init>(r7)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: p394yd.C3376n.f.c(yd.n$b, yd.k, yd.g):boolean");
        }
    }

    /* JADX INFO: renamed from: yd.n$g */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class g extends AbstractC3374l {
        public g(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
            }
            if (!Td.i.d(interfaceC3369g).Q(Td.i.d(interfaceC3373k))) {
                return false;
            }
            C3376n.f38056o.a(interfaceC3373k, interfaceC3369g);
            return true;
        }
    }

    /* JADX INFO: renamed from: yd.n$h */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class h extends AbstractC3374l {
        public h(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g != null) {
                return true;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: yd.n$i */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class i extends AbstractC3374l {
        public i(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: yd.n$j */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class j extends AbstractC3374l {
        public j(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: yd.n$k */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class k extends AbstractC3374l {
        public k(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: yd.n$l */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class l extends AbstractC3374l {
        public l(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
        }
    }

    static {
        d dVar = new d(h0.e.f38034c);
        f38042a = dVar;
        e eVar = new e(h0.f.f38035c);
        f38043b = eVar;
        f fVar = new f(h0.g.f38036c);
        f38044c = fVar;
        g gVar = new g(h0.b.f38031c);
        f38045d = gVar;
        h hVar = new h(h0.h.f38037c);
        f38046e = hVar;
        i iVar = new i(h0.d.f38033c);
        f38047f = iVar;
        j jVar = new j(h0.a.f38030c);
        f38048g = jVar;
        k kVar = new k(h0.c.f38032c);
        f38049h = kVar;
        l lVar = new l(h0.i.f38038c);
        f38050i = lVar;
        AbstractC3377o[] elements = {dVar, eVar, gVar, iVar};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collections.unmodifiableSet(C2978n.I(elements));
        HashMap map = new HashMap(6);
        map.put(eVar, 0);
        map.put(dVar, 0);
        map.put(gVar, 1);
        map.put(fVar, 1);
        map.put(hVar, 2);
        f38051j = Collections.unmodifiableMap(map);
        f38052k = hVar;
        f38053l = new a();
        f38054m = new b();
        f38055n = new c();
        try {
            Iterator it = Arrays.asList(new p173ke.l[0]).iterator();
            f38056o = it.hasNext() ? (p173ke.l) it.next() : ke.l.a.f31129a;
            f38057p = new HashMap();
            f(dVar);
            f(eVar);
            f(fVar);
            f(gVar);
            f(hVar);
            f(iVar);
            f(jVar);
            f(kVar);
            f(lVar);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    @Nullable
    public static Integer b(@NotNull AbstractC3377o visibility, @NotNull AbstractC3377o visibility2) {
        if (visibility == null) {
            a(12);
            throw null;
        }
        if (visibility2 == null) {
            a(13);
            throw null;
        }
        Intrinsics.checkNotNullParameter(visibility2, "visibility");
        Integer numA = visibility.a().a(visibility2.a());
        if (numA != null) {
            return numA;
        }
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Integer numA2 = visibility2.a().a(visibility.a());
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    @Nullable
    public static InterfaceC3373k c(@Nullable b bVar, @NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull InterfaceC3369g interfaceC3369g) {
        InterfaceC3373k interfaceC3373kC;
        if (callableMemberDescriptor == null) {
            a(8);
            throw null;
        }
        if (interfaceC3369g == null) {
            a(9);
            throw null;
        }
        for (InterfaceC3373k interfaceC3373k = (InterfaceC3373k) callableMemberDescriptor.G0(); interfaceC3373k != null && interfaceC3373k.getVisibility() != f38047f; interfaceC3373k = (InterfaceC3373k) Td.i.i(interfaceC3373k, InterfaceC3373k.class, true)) {
            if (!interfaceC3373k.getVisibility().c(bVar, interfaceC3373k, interfaceC3369g)) {
                return interfaceC3373k;
            }
        }
        if (!(callableMemberDescriptor instanceof U) || (interfaceC3373kC = c(bVar, ((U) callableMemberDescriptor).p0(), interfaceC3369g)) == null) {
            return null;
        }
        return interfaceC3373kC;
    }

    public static boolean d(@NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(7);
            throw null;
        }
        U uF = Td.i.f(interfaceC3369g);
        if (uF != U.f38019a) {
            return uF.equals(Td.i.f(interfaceC3373k));
        }
        return false;
    }

    public static boolean e(@NotNull AbstractC3377o abstractC3377o) {
        if (abstractC3377o != null) {
            return abstractC3377o == f38042a || abstractC3377o == f38043b;
        }
        a(14);
        throw null;
    }

    public static void f(AbstractC3374l abstractC3374l) {
        f38057p.put(abstractC3374l.f38041a, abstractC3374l);
    }

    @NotNull
    public static AbstractC3377o g(@NotNull i0 i0Var) {
        if (i0Var == null) {
            a(15);
            throw null;
        }
        AbstractC3377o abstractC3377o = (AbstractC3377o) f38057p.get(i0Var);
        if (abstractC3377o != null) {
            return abstractC3377o;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + i0Var);
    }
}
