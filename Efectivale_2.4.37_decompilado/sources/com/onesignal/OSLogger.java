package com.onesignal;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface OSLogger {
    void debug(@NonNull String str);

    void error(@NonNull String str);

    void error(@NonNull String str, @NonNull Throwable th);

    void info(@NonNull String str);

    void verbose(@NonNull String str);

    void warning(@NonNull String str);
}
