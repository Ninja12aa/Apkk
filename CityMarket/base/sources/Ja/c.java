package Ja;

import android.os.Bundle;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.z;
import com.onesignal.notifications.services.HmsMessageServiceOneSignal;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneSignalHmsEventBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJa/c;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f3854a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f3855b = new AtomicBoolean(true);

    private c() {
    }

    public static void a(@NotNull HmsMessageServiceOneSignal context, @NotNull String token, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        if (!f3855b.compareAndSet(true, false)) {
            S9.a.d("OneSignalHmsEventBridge ignoring onNewToken - HMS token: " + token + " Bundle: " + bundle, null);
            return;
        }
        S9.a.d("OneSignalHmsEventBridge onNewToken - HMS token: " + token + " Bundle: " + bundle, null);
        z.f25743a.f(context);
        F.g(new b(token, null));
    }
}
