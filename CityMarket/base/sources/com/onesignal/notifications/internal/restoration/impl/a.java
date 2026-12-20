package com.onesignal.notifications.internal.restoration.impl;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationRestoreWorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager$NotificationRestoreWorker", f = "NotificationRestoreWorkManager.kt", l = {30, 43}, m = "doWork")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NotificationRestoreWorkManager.NotificationRestoreWorker f25980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f25981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f25982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotificationRestoreWorkManager.NotificationRestoreWorker f25983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25984e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(NotificationRestoreWorkManager.NotificationRestoreWorker notificationRestoreWorker, b<? super a> bVar) {
        super(bVar);
        this.f25983d = notificationRestoreWorker;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25982c = obj;
        this.f25984e |= Integer.MIN_VALUE;
        return this.f25983d.a(this);
    }
}
