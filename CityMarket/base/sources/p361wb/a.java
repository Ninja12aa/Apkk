package p361wb;

import android.app.NotificationManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationSummaryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", l = {112, 122, 131}, m = "clearNotificationOnSummaryClick")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f36886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f36887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NotificationManager f36888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f36889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f36890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36891f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, b<? super a> bVar) {
        super(bVar);
        this.f36890e = eVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36889d = obj;
        this.f36891f |= Integer.MIN_VALUE;
        return this.f36890e.b(null, this);
    }
}
