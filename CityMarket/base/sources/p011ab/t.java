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
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository", f = "NotificationRepository.kt", l = {134}, m = "markAsDismissed")
public final class t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f10743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b bVar, b<? super t> bVar2) {
        super(bVar2);
        this.f10745c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10744b = obj;
        this.f10746d |= Integer.MIN_VALUE;
        b.a aVar = b.f10656f;
        return this.f10745c.q(0, false, this);
    }
}
