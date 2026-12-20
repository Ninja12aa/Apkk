package p106gb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService", f = "NotificationLifecycleService.kt", l = {182}, m = "notificationOpened")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f27594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONArray f27595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f27596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f27597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27598e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar, b<? super g> bVar) {
        super(bVar);
        this.f27597d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f27596c = obj;
        this.f27598e |= Integer.MIN_VALUE;
        return this.f27597d.h(null, null, this);
    }
}
