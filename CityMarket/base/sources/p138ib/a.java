package p138ib;

import io.flutter.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationLimitManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.limiting.impl.NotificationLimitManager", f = "NotificationLimitManager.kt", l = {21, Build.API_LEVELS.API_23, 30}, m = "clearOldestOverLimit")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f28858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f28860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f28861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, b<? super a> bVar) {
        super(bVar);
        this.f28861d = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f28860c = obj;
        this.f28862e |= Integer.MIN_VALUE;
        return this.f28861d.a(0, this);
    }
}
