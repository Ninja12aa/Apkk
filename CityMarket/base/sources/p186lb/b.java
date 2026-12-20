package p186lb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", l = {179}, m = "addChildNotifications")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONArray f33111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f33113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f33113c = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33112b = obj;
        this.f33114d |= Integer.MIN_VALUE;
        return this.f33113c.b(null, null, this);
    }
}
