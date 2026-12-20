package Id;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: ModuleClassResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Xd.b f3246a;

    @Override // Id.n
    @Nullable
    public final InterfaceC3364b a(@NotNull Md.g javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Xd.b bVar = this.f3246a;
        if (bVar != null) {
            return bVar.a(javaClass);
        }
        Intrinsics.l("resolver");
        throw null;
    }
}
