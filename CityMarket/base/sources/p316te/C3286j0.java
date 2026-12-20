package p316te;

import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: te.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3286j0 {
    @NotNull
    public static final C a(@NotNull Executor executor) {
        C c10;
        W w10 = executor instanceof W ? (W) executor : null;
        return (w10 == null || (c10 = w10.f36275a) == null) ? new C3284i0(executor) : c10;
    }
}
