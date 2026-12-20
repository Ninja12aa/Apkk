package com.onesignal.notifications.internal.ingress;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker", f = "NotificationIngress.kt", l = {162, 175}, m = "doWork")
public final class k extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NotificationIngressDrainWorker f25957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f25958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f25959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f25961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NotificationIngressDrainWorker f25962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25963g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(NotificationIngressDrainWorker notificationIngressDrainWorker, p045cd.b<? super k> bVar) {
        super(bVar);
        this.f25962f = notificationIngressDrainWorker;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25961e = obj;
        this.f25963g |= Integer.MIN_VALUE;
        return this.f25962f.a(this);
    }
}
