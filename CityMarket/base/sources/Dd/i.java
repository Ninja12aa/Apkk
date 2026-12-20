package Dd;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p046ce.InterfaceC1522v;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: RuntimeErrorReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements InterfaceC1522v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final i f1309b = new i();

    private i() {
    }

    @Override // p046ce.InterfaceC1522v
    public final void a(@NotNull InterfaceC3364b descriptor, @NotNull ArrayList unresolvedSuperClasses) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // p046ce.InterfaceC1522v
    public final void b(@NotNull CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
