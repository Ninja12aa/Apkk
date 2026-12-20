package Oa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.backend.impl.NotificationBackendService", f = "NotificationBackendService.kt", l = {43}, m = "updateNotificationAsOpened")
public final class a extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5538c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, p045cd.b<? super a> bVar) {
        super(bVar);
        this.f5537b = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5536a = obj;
        this.f5538c |= Integer.MIN_VALUE;
        return this.f5537b.b(null, null, null, null, this);
    }
}
