package p361wb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationSummaryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", l = {27, 30}, m = "updatePossibleDependentSummaryOnDismiss")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f36905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f36907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, b<? super d> bVar) {
        super(bVar);
        this.f36907c = eVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36906b = obj;
        this.f36908d |= Integer.MIN_VALUE;
        return this.f36907c.c(0, this);
    }
}
