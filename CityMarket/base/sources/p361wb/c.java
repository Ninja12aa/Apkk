package p361wb;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationSummaryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", l = {90, 99}, m = "restoreSummary")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f36900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f36901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f36903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36904e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, b<? super c> bVar) {
        super(bVar);
        this.f36903d = eVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36902c = obj;
        this.f36904e |= Integer.MIN_VALUE;
        return this.f36903d.e(null, this);
    }
}
