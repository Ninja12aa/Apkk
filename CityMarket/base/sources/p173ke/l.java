package p173ke;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3373k;

/* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface l {

    /* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f31129a = new a();

        private a() {
        }

        @Override // p173ke.l
        public final void a(@NotNull InterfaceC3373k what, @NotNull InterfaceC3369g from) {
            Intrinsics.checkNotNullParameter(what, "what");
            Intrinsics.checkNotNullParameter(from, "from");
        }
    }

    void a(@NotNull InterfaceC3373k interfaceC3373k, @NotNull InterfaceC3369g interfaceC3369g);
}
