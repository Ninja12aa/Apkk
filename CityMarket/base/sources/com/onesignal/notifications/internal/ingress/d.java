package com.onesignal.notifications.internal.ingress;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.ingress.NotificationIngress", f = "NotificationIngress.kt", l = {88}, m = "enqueueRestore")
public final class d extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f25936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25937c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, p045cd.b<? super d> bVar) {
        super(bVar);
        this.f25936b = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25935a = obj;
        this.f25937c |= Integer.MIN_VALUE;
        return this.f25936b.b(null, this);
    }
}
