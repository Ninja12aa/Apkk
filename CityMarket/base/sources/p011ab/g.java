package p011ab;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.F;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository", f = "NotificationRepository.kt", l = {175}, m = "doesNotificationExist")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f10684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10687d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, b<? super g> bVar2) {
        super(bVar2);
        this.f10686c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10685b = obj;
        this.f10687d |= Integer.MIN_VALUE;
        return this.f10686c.a(null, this);
    }
}
