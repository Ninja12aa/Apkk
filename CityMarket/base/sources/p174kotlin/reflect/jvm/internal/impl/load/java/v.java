package p174kotlin.reflect.jvm.internal.impl.load.java;

import Td.i;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.AbstractC3374l;
import p394yd.C;
import p394yd.C3376n;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3373k;
import p394yd.i0;

/* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f31697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f31698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final c f31699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final HashMap f31700d;

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class a extends AbstractC3374l {
        public a(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable C3376n.b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g != null) {
                return v.c(interfaceC3373k, interfaceC3369g);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
        }
    }

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class b extends AbstractC3374l {
        public b(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable C3376n.b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g != null) {
                return v.b(bVar, interfaceC3373k, interfaceC3369g);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
        }
    }

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class c extends AbstractC3374l {
        public c(i0 i0Var) {
            super(i0Var);
        }

        @Override // p394yd.AbstractC3377o
        public final boolean c(@Nullable C3376n.b bVar, @NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
            if (interfaceC3369g != null) {
                return v.b(bVar, interfaceC3373k, interfaceC3369g);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    static {
        a aVar = new a(Cd.a.f1080c);
        f31697a = aVar;
        b bVar = new b(Cd.c.f1082c);
        f31698b = bVar;
        c cVar = new c(Cd.b.f1081c);
        f31699c = cVar;
        HashMap map = new HashMap();
        f31700d = map;
        map.put(aVar.f38041a, aVar);
        map.put(bVar.f38041a, bVar);
        map.put(cVar.f38041a, cVar);
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(C3376n.b bVar, InterfaceC3373k interfaceC3373k, InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g == null) {
            a(1);
            throw null;
        }
        int i10 = i.f8218a;
        if (c(interfaceC3373k instanceof CallableMemberDescriptor ? i.t((CallableMemberDescriptor) interfaceC3373k) : interfaceC3373k, interfaceC3369g)) {
            return true;
        }
        return C3376n.f38044c.c(bVar, interfaceC3373k, interfaceC3369g);
    }

    public static boolean c(@NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g) {
        if (interfaceC3373k == null) {
            a(2);
            throw null;
        }
        if (interfaceC3369g == null) {
            a(3);
            throw null;
        }
        C c10 = (C) i.i(interfaceC3373k, C.class, false);
        C c11 = (C) i.i(interfaceC3369g, C.class, false);
        return (c11 == null || c10 == null || !c10.d().equals(c11.d())) ? false : true;
    }
}
