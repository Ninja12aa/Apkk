package com.onesignal.notifications.services;

import Ja.a;
import K8.c;
import K8.d;
import android.os.Bundle;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.z;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HmsMessageServiceOneSignal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/notifications/services/HmsMessageServiceOneSignal;", "LK8/c;", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HmsMessageServiceOneSignal extends c {
    @Override // K8.c
    public final void h(@NotNull d message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Ja.c.f3854a.getClass();
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        z.f25743a.f(this);
        F.f(new a(this, message, null));
    }

    @Override // K8.c
    public final void i(@NotNull Bundle bundle, @NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        S9.a.b("HmsMessageServiceOneSignal onNewToken refresh token:" + token);
        Ja.c.f3854a.getClass();
        Ja.c.a(this, token, bundle);
    }

    @Override // K8.c
    public final void j(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        S9.a.b("HmsMessageServiceOneSignal onNewToken refresh token:" + token);
        Ja.c.f3854a.getClass();
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        Ja.c.a(this, token, null);
    }
}
