package p106gb;

import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService", f = "NotificationLifecycleService.kt", l = {StatusLine.HTTP_PERM_REDIRECT}, m = "openDestinationActivity")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f27608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27609c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a aVar, b<? super k> bVar) {
        super(bVar);
        this.f27608b = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f27607a = obj;
        this.f27609c |= Integer.MIN_VALUE;
        return this.f27608b.d(null, null, this);
    }
}
