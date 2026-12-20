package X1;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    default void a(@NonNull Runnable runnable) {
        ((b) this).f9327a.execute(runnable);
    }
}
