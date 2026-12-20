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
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository", f = "NotificationRepository.kt", l = {453}, m = "listNotificationsForGroup")
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f10718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f10720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10721d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b bVar, b<? super o> bVar2) {
        super(bVar2);
        this.f10720c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10719b = obj;
        this.f10721d |= Integer.MIN_VALUE;
        return this.f10720c.h(null, this);
    }
}
