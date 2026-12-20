package p052d4;

import Cc.e;
import J2.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendDisplayedIamAction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/mobileengage/iam/dialog/action/SendDisplayedIamAction;", "Lcom/emarsys/mobileengage/iam/dialog/action/OnDialogShownAction;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/event/EventServiceInternal;)V", "execute", "", "campaignId", "", "sid", "url", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f26452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y3.c f26453b;

    public c(@NotNull a concurrentHandlerHolder, @NotNull Y3.c eventServiceInternal) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        this.f26452a = concurrentHandlerHolder;
        this.f26453b = eventServiceInternal;
    }

    @Override // p052d4.a
    public final void a(@NotNull String campaignId, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        b.b(campaignId, "CampaignId must not be null!");
        this.f26452a.f3391a.a(new e(campaignId, str, str2, this, 6));
    }
}
