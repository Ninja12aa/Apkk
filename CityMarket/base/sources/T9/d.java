package T9;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LT9/d;", "LCa/j;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements Ca.j {
    @Override // Ca.j
    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        S9.a.c(message, null);
    }

    @Override // Ca.j
    public final void b(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        S9.a.b(message);
    }

    @Override // Ca.j
    public final void c(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        S9.a.d(message, null);
    }

    @Override // Ca.j
    public final void d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        S9.a.i(message, null);
    }
}
