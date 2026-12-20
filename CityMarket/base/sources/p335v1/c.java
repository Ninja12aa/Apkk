package p335v1;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: StartupException.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends RuntimeException {
    public c(@NonNull String str) {
        super(str);
    }

    public c(@NonNull String str, @NonNull Throwable th) {
        super(str, th);
    }

    public c(@NonNull Throwable th) {
        super(th);
    }
}
