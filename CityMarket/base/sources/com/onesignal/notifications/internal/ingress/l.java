package com.onesignal.notifications.internal.ingress;

import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker", f = "NotificationIngress.kt", l = {MlKitException.CODE_SCANNER_UNAVAILABLE}, m = "processRecord")
public final class l extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NotificationIngressDrainWorker f25964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f25965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f25966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f25967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NotificationIngressDrainWorker f25968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(NotificationIngressDrainWorker notificationIngressDrainWorker, p045cd.b<? super l> bVar) {
        super(bVar);
        this.f25968e = notificationIngressDrainWorker;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25967d = obj;
        this.f25969f |= Integer.MIN_VALUE;
        int i10 = NotificationIngressDrainWorker.f25924i;
        return this.f25968e.f(null, null, this);
    }
}
