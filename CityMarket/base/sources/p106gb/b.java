package p106gb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.F;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService", f = "NotificationLifecycleService.kt", l = {127}, m = "canOpenNotification")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f27567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f27569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27570d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f27569c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f27568b = obj;
        this.f27570d |= Integer.MIN_VALUE;
        return this.f27569c.a(null, null, this);
    }
}
