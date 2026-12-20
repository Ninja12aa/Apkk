package p106gb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.F;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService", f = "NotificationLifecycleService.kt", l = {99}, m = "canReceiveNotification")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f27576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f27578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, b<? super d> bVar) {
        super(bVar);
        this.f27578c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f27577b = obj;
        this.f27579d |= Integer.MIN_VALUE;
        return this.f27578c.b(null, this);
    }
}
