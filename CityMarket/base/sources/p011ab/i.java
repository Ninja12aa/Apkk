package p011ab;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository", f = "NotificationRepository.kt", l = {528}, m = "getAndroidIdForGroup")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f10693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(b bVar, b<? super i> bVar2) {
        super(bVar2);
        this.f10695c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10694b = obj;
        this.f10696d |= Integer.MIN_VALUE;
        return this.f10695c.b(null, false, this);
    }
}
