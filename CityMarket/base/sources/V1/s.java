package V1;

import android.annotation.SuppressLint;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WorkSpecDao.kt */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public interface s {
    void a(@NotNull String str);

    @NotNull
    ArrayList b();

    void c(@NotNull String str);

    int d(long j10, @NotNull String str);

    @NotNull
    ArrayList e(@NotNull String str);

    @NotNull
    ArrayList f(long j10);

    @NotNull
    ArrayList g(int i10);

    void h(@NotNull r rVar);

    @NotNull
    ArrayList i();

    void j(@NotNull String str, @NotNull androidx.work.d dVar);

    void k(long j10, @NotNull String str);

    int l(@NotNull String str, @NotNull WorkInfo$State workInfo$State);

    @NotNull
    ArrayList m();

    boolean n();

    @NotNull
    ArrayList o(@NotNull String str);

    @Nullable
    WorkInfo$State p(@NotNull String str);

    @Nullable
    r q(@NotNull String str);

    int r(@NotNull String str);

    @NotNull
    ArrayList s(@NotNull String str);

    @NotNull
    ArrayList t(@NotNull String str);

    int u(@NotNull String str);

    int v();
}
