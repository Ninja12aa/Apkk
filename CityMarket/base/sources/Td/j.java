package Td;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.C3386y;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.M;
import p394yd.N;
import p394yd.d0;
import p394yd.g0;

/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8219a = 0;

    static {
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmInline");
        p174kotlin.reflect.jvm.internal.impl.name.b.f32384d.getClass();
        kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar);
    }

    public static final boolean a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        d0<Y> d0VarZ0;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        if (callableMemberDescriptor instanceof N) {
            M mB0 = ((N) callableMemberDescriptor).B0();
            Intrinsics.checkNotNullExpressionValue(mB0, "getCorrespondingProperty(...)");
            Intrinsics.checkNotNullParameter(mB0, "<this>");
            if (mB0.l0() == null) {
                InterfaceC3369g interfaceC3369gE = mB0.e();
                InterfaceC3364b interfaceC3364b = interfaceC3369gE instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE : null;
                if (interfaceC3364b != null && (d0VarZ0 = interfaceC3364b.z0()) != null) {
                    p174kotlin.reflect.jvm.internal.impl.name.f name = mB0.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (d0VarZ0.a(name)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        return (interfaceC3369g instanceof InterfaceC3364b) && (((InterfaceC3364b) interfaceC3369g).z0() instanceof p394yd.r);
    }

    public static final boolean c(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ != null) {
            return b(interfaceC3366dQ);
        }
        return false;
    }

    public static final boolean d(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        return (interfaceC3369g instanceof InterfaceC3364b) && (((InterfaceC3364b) interfaceC3369g).z0() instanceof C3386y);
    }

    public static final boolean e(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        if (g0Var.l0() == null) {
            InterfaceC3369g interfaceC3369gE = g0Var.e();
            p174kotlin.reflect.jvm.internal.impl.name.f fVar = null;
            InterfaceC3364b interfaceC3364b = interfaceC3369gE instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE : null;
            if (interfaceC3364b != null) {
                int i10 = Wd.e.f9182a;
                d0<Y> d0VarZ0 = interfaceC3364b.z0();
                p394yd.r rVar = d0VarZ0 instanceof p394yd.r ? (p394yd.r) d0VarZ0 : null;
                if (rVar != null) {
                    fVar = rVar.f38060a;
                }
            }
            if (Intrinsics.a(fVar, g0Var.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        return b(interfaceC3369g) || d(interfaceC3369g);
    }

    public static final boolean g(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ != null) {
            return f(interfaceC3366dQ);
        }
        return false;
    }

    public static final boolean h(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ == null || !d(interfaceC3366dQ)) {
            return false;
        }
        p174kotlin.reflect.jvm.internal.impl.types.checker.t.f32781a.getClass();
        return !kotlin.reflect.jvm.internal.impl.types.checker.b.a.I(p10);
    }

    @Nullable
    public static final Y i(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
        if (interfaceC3364b == null) {
            return null;
        }
        int i10 = Wd.e.f9182a;
        d0<Y> d0VarZ0 = interfaceC3364b.z0();
        p394yd.r rVar = d0VarZ0 instanceof p394yd.r ? (p394yd.r) d0VarZ0 : null;
        if (rVar != null) {
            return (Y) rVar.f38061b;
        }
        return null;
    }
}
