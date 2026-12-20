package com.onesignal.notifications.internal.generation.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationWorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager$NotificationGenerationWorker", f = "NotificationGenerationWorkManager.kt", l = {79, 98}, m = "doWork")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f25920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NotificationGenerationWorkManager.NotificationGenerationWorker f25922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(NotificationGenerationWorkManager.NotificationGenerationWorker notificationGenerationWorker, b<? super a> bVar) {
        super(bVar);
        this.f25922c = notificationGenerationWorker;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25921b = obj;
        this.f25923d |= Integer.MIN_VALUE;
        return this.f25922c.a(this);
    }
}
