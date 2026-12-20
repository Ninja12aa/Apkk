package p173ke;

import Wd.e;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p141ie.d;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.C3047f0;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p378xd.o;
import p378xd.p;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;
import p394yd.f0;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f31124a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f31125b = "second parameter must be of type KProperty<*> or its supertype";

    private j() {
    }

    @Override // p173ke.f
    public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
        Y yD;
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        f0 f0Var = functionDescriptor.h().get(1);
        o.b bVar = o.f37439d;
        Intrinsics.c(f0Var);
        InterfaceC3385x module = e.j(f0Var);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(module, "module");
        InterfaceC3364b interfaceC3364bA = C3379q.a(module, p.a.f37480S);
        if (interfaceC3364bA == null) {
            yD = null;
        } else {
            o0.f32825b.getClass();
            o0 o0Var = o0.f32826c;
            List<p394yd.Y> parameters = interfaceC3364bA.k().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            Object objZ = CollectionsKt.Z(parameters);
            Intrinsics.checkNotNullExpressionValue(objZ, "single(...)");
            yD = T.d(o0Var, interfaceC3364bA, C2979o.c(new C3047f0((p394yd.Y) objZ)));
        }
        if (yD == null) {
            return false;
        }
        P type = f0Var.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (type == null) {
            D0.a(2);
            throw null;
        }
        F0 f0I = D0.i(type, false);
        Intrinsics.checkNotNullExpressionValue(f0I, "makeNotNullable(...)");
        return d.i(yD, f0I);
    }

    @Override // p173ke.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // p173ke.f
    @NotNull
    public final String getDescription() {
        return f31125b;
    }
}
