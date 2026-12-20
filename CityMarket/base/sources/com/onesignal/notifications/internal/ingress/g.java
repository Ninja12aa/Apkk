package com.onesignal.notifications.internal.ingress;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.ingress.NotificationIngress", f = "NotificationIngress.kt", l = {101}, m = "scheduleDrainDurably")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f25947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25948c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, p045cd.b<? super g> bVar) {
        super(bVar);
        this.f25947b = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25946a = obj;
        this.f25948c |= Integer.MIN_VALUE;
        i iVar = i.f25954a;
        return this.f25947b.e(null, this);
    }
}
