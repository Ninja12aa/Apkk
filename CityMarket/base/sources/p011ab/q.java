package p011ab;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository", f = "NotificationRepository.kt", l = {554}, m = "listNotificationsForOutstanding")
public final class q extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f10727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(b bVar, b<? super q> bVar2) {
        super(bVar2);
        this.f10729c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10728b = obj;
        this.f10730d |= Integer.MIN_VALUE;
        return this.f10729c.d(null, this);
    }
}
