package p020b4;

import Q2.a;
import android.app.Activity;
import com.emarsys.core.activity.ActivityLifecycleAction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushToInAppAction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/emarsys/mobileengage/iam/PushToInAppAction;", "Lcom/emarsys/core/activity/ActivityLifecycleAction;", "overlayInAppPresenter", "Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;", "campaignId", "", "html", "sid", "url", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "priority", "", "repeatable", "", "triggeringLifecycle", "Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "<init>", "(Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/emarsys/core/provider/timestamp/TimestampProvider;IZLcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;)V", "getPriority", "()I", "getRepeatable", "()Z", "getTriggeringLifecycle", "()Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "execute", "", "activity", "Landroid/app/Activity;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements ActivityLifecycleAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f16254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f16255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f16256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f16257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f16258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final a f16259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f16261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ActivityLifecycleAction.ActivityLifecycle f16262i;

    public j(@NotNull i overlayInAppPresenter, @NotNull String campaignId, @NotNull String html, @Nullable String str, @Nullable String str2, @NotNull a timestampProvider, int i10, boolean z10, @NotNull ActivityLifecycleAction.ActivityLifecycle triggeringLifecycle) {
        Intrinsics.checkNotNullParameter(overlayInAppPresenter, "overlayInAppPresenter");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(html, "html");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(triggeringLifecycle, "triggeringLifecycle");
        this.f16254a = overlayInAppPresenter;
        this.f16255b = campaignId;
        this.f16256c = html;
        this.f16257d = str;
        this.f16258e = str2;
        this.f16259f = timestampProvider;
        this.f16260g = i10;
        this.f16261h = z10;
        this.f16262i = triggeringLifecycle;
    }

    public /* synthetic */ j(i iVar, String str, String str2, String str3, String str4, a aVar, int i10, boolean z10, ActivityLifecycleAction.ActivityLifecycle activityLifecycle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, str, str2, str3, str4, aVar, (i11 & 64) != 0 ? 900 : i10, (i11 & 128) != 0 ? false : z10, (i11 & 256) != 0 ? ActivityLifecycleAction.ActivityLifecycle.RESUME : activityLifecycle);
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF16260g() {
        return this.f16260g;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    public final void b(@Nullable Activity activity) throws InterruptedException {
        this.f16259f.getClass();
        this.f16254a.a(System.currentTimeMillis(), this.f16255b, this.f16257d, this.f16258e, null, this.f16256c);
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ActivityLifecycleAction.ActivityLifecycle getF16262i() {
        return this.f16262i;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF16261h() {
        return this.f16261h;
    }
}
