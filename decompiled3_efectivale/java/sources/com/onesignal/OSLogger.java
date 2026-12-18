package com.onesignal;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface OSLogger {
    void debug(@NonNull String str);

    void error(@NonNull String str);

    void error(@NonNull String str, @NonNull Throwable th);

    void info(@NonNull String str);

    void verbose(@NonNull String str);

    void warning(@NonNull String str);
}
