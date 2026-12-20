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
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository", f = "NotificationRepository.kt", l = {394}, m = "getAndroidIdFromCollapseKey")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f10702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10705d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b bVar, b<? super k> bVar2) {
        super(bVar2);
        this.f10704c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10703b = obj;
        this.f10705d |= Integer.MIN_VALUE;
        return this.f10704c.n(null, this);
    }
}
