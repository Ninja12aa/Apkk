package p020b4;

import F.E;
import J2.a;
import android.app.Activity;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p036c4.b;
import p083f3.d;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverlayInAppPresenter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJH\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "dialogProvider", "Lcom/emarsys/mobileengage/iam/dialog/IamDialogProvider;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "currentActivityWatchdog", "Lcom/emarsys/core/activity/TransitionSafeCurrentActivityWatchdog;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/iam/dialog/IamDialogProvider;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/activity/TransitionSafeCurrentActivityWatchdog;)V", "showingInProgress", "", "present", "", "campaignId", "", "sid", "url", "requestId", "startTimestamp", "", "html", "messageLoadedListener", "Lcom/emarsys/mobileengage/iam/webview/MessageLoadedListener;", "handleError", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f16249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f16250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Q2.a f16251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p240p2.b f16252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16253e;

    public i(@NotNull a concurrentHandlerHolder, @NotNull b dialogProvider, @NotNull Q2.a timestampProvider, @NotNull p240p2.b currentActivityWatchdog) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(dialogProvider, "dialogProvider");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(currentActivityWatchdog, "currentActivityWatchdog");
        this.f16249a = concurrentHandlerHolder;
        this.f16250b = dialogProvider;
        this.f16251c = timestampProvider;
        this.f16252d = currentActivityWatchdog;
    }

    public final void a(final long j10, @NotNull final String campaignId, @Nullable final String str, @Nullable final String str2, @Nullable final String str3, @NotNull final String html) throws InterruptedException {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(html, "html");
        Activity activityA = this.f16252d.a();
        Intrinsics.checkNotNullParameter(activityA, "<this>");
        t supportFragmentManager = activityA instanceof ActivityC1473j ? ((ActivityC1473j) activityA).getSupportFragmentManager() : null;
        if ((supportFragmentManager != null ? supportFragmentManager.E("MOBILE_ENGAGE_IAM_DIALOG_TAG") : null) != null || this.f16253e) {
            return;
        }
        this.f16253e = true;
        this.f16249a.b(new Runnable() { // from class: b4.g
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                i iVar = this.f16239a;
                String str4 = campaignId;
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                String str8 = html;
                long j11 = j10;
                String str9 = null;
                Object[] objArr = 0;
                try {
                    p036c4.a aVarA = iVar.f16250b.a(str4, str5, str6, str7);
                    Activity activityA2 = iVar.f16252d.a();
                    aVarA.h(str8, new p084f4.b(str4, str5, str6), new h(j11, iVar, aVarA), activityA2);
                    Intrinsics.checkNotNullParameter(activityA2, "<this>");
                    t supportFragmentManager2 = activityA2 instanceof ActivityC1473j ? ((ActivityC1473j) activityA2).getSupportFragmentManager() : null;
                    if (supportFragmentManager2 == null) {
                        iVar.f16249a.f3391a.a(new E(iVar, 14));
                        return;
                    }
                    if (supportFragmentManager2.E("MOBILE_ENGAGE_IAM_DIALOG_TAG") != null || supportFragmentManager2.O()) {
                        return;
                    }
                    aVarA.f15057n = false;
                    aVarA.f15058o = true;
                    C1464a c1464a = new C1464a(supportFragmentManager2);
                    c1464a.f14914o = true;
                    c1464a.c(0, aVarA, "MOBILE_ENGAGE_IAM_DIALOG_TAG", 1);
                    if (c1464a.f14906g) {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                    c1464a.f14984q.B(c1464a, false);
                } catch (Exception e10) {
                    d.a aVar = d.f27256h;
                    p098g3.b bVar = new p098g3.b(e10, str9, 2, objArr == true ? 1 : 0);
                    aVar.getClass();
                    d.a.b(bVar);
                    iVar.f16249a.f3391a.a(new E(iVar, 14));
                }
            }
        });
    }
}
