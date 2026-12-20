package com.onesignal.notifications.internal.ingress;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.ingress.NotificationIngress", f = "NotificationIngress.kt", l = {56}, m = "persistFcm")
public final class f extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f25944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25945c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, p045cd.b<? super f> bVar) {
        super(bVar);
        this.f25944b = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25943a = obj;
        this.f25945c |= Integer.MIN_VALUE;
        return this.f25944b.d(null, null, null, this);
    }
}
