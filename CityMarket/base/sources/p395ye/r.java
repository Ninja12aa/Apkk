package p395ye;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p316te.C0;

/* JADX INFO: compiled from: MainDispatcherFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface r {
    @Nullable
    default String a() {
        return null;
    }

    @NotNull
    C0 b(@NotNull List<? extends r> list);

    int c();
}
