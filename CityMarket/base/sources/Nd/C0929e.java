package Nd;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: Nd.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0929e implements p409zd.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0929e f5187a = new C0929e();

    private C0929e() {
    }

    @Override // p409zd.c
    @NotNull
    public final Map<p174kotlin.reflect.jvm.internal.impl.name.f, p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // p409zd.c
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        InterfaceC3364b interfaceC3364bD = Wd.e.d(this);
        if (interfaceC3364bD == null) {
            return null;
        }
        if (p093fe.i.f(interfaceC3364bD)) {
            interfaceC3364bD = null;
        }
        if (interfaceC3364bD != null) {
            return Wd.e.c(interfaceC3364bD);
        }
        return null;
    }

    @Override // p409zd.c
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.types.P getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // p409zd.c
    @NotNull
    public final p394yd.T j() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @NotNull
    public final String toString() {
        return "[EnhancedType]";
    }
}
