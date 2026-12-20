package p287s1;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SupportSQLiteDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
public interface g extends Closeable {
    @NotNull
    k I(@NotNull String str);

    boolean J0();

    boolean R0();

    @NotNull
    Cursor T(@NotNull j jVar);

    void Y();

    void Z();

    boolean isOpen();

    void k0();

    void s();

    @NotNull
    Cursor x(@NotNull j jVar, @Nullable CancellationSignal cancellationSignal);

    void y(@NotNull String str);
}
