package p052d4;

import A3.f;
import C2.c;
import C2.d;
import J2.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaveDisplayedIamAction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/emarsys/mobileengage/iam/dialog/action/SaveDisplayedIamAction;", "Lcom/emarsys/mobileengage/iam/dialog/action/OnDialogShownAction;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "repository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/provider/timestamp/TimestampProvider;)V", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "setConcurrentHandlerHolder", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "getRepository", "()Lcom/emarsys/core/database/repository/Repository;", "setRepository", "(Lcom/emarsys/core/database/repository/Repository;)V", "getTimestampProvider", "()Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "setTimestampProvider", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;)V", "execute", "", "campaignId", "", "sid", "url", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f26449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<p115h4.a, d> f26450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Q2.a f26451c;

    public b(@NotNull a concurrentHandlerHolder, @NotNull c<p115h4.a, d> repository, @NotNull Q2.a timestampProvider) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        this.f26449a = concurrentHandlerHolder;
        this.f26450b = repository;
        this.f26451c = timestampProvider;
    }

    @Override // p052d4.a
    public final void a(@NotNull String campaignId, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.f26449a.f3391a.a(new f(26, campaignId, this));
    }
}
