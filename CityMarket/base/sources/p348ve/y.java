package p348ve;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface y<E> {
    void b(@Nullable CancellationException cancellationException);

    @NotNull
    j<E> iterator();
}
