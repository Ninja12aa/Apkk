package com.onesignal.notifications.internal.ingress;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/j;", "LM9/b;", "Ln9/e;", "applicationService", "<init>", "(Ln9/e;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class j implements M9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f25956a;

    public j(@NotNull p215n9.e applicationService) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        this.f25956a = applicationService;
    }

    @Override // M9.b
    public final void start() {
        try {
            i iVar = i.f25954a;
            Context contextF = this.f25956a.f();
            iVar.getClass();
            i.a(contextF);
        } catch (Exception e10) {
            S9.a.i("Notification ingress startup drain scheduling failed", e10);
        }
    }
}
