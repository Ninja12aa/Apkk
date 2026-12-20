package p173ke;

import Wd.e;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p394yd.f0;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f31130a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f31131b = "should not have varargs or parameters with default values";

    private m() {
    }

    @Override // p173ke.f
    public final boolean a(@NotNull JavaMethodDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        List<f0> listH = functionDescriptor.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        List<f0> list = listH;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (f0 f0Var : list) {
            Intrinsics.c(f0Var);
            if (e.a(f0Var) || f0Var.k0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p173ke.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // p173ke.f
    @NotNull
    public final String getDescription() {
        return f31131b;
    }
}
