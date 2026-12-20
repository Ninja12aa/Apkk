package p036c4;

import C2.c;
import C2.d;
import J2.a;
import android.os.Bundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p020b4.e;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IamDialogProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/emarsys/mobileengage/iam/dialog/IamDialogProvider;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "inAppInternal", "Lcom/emarsys/mobileengage/iam/InAppInternal;", "displayedIamRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "webViewProvider", "Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/mobileengage/iam/InAppInternal;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;)V", "provideDialog", "Lcom/emarsys/mobileengage/iam/dialog/IamDialog;", "campaignId", "", "sid", "url", "requestId", "dialogActions", "", "Lcom/emarsys/mobileengage/iam/dialog/action/OnDialogShownAction;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f16468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Q2.a f16469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f16470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final c<p115h4.a, d> f16471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p163k4.e f16472e;

    public b(@NotNull a concurrentHandlerHolder, @NotNull Q2.a timestampProvider, @NotNull e inAppInternal, @NotNull c<p115h4.a, d> displayedIamRepository, @NotNull p163k4.e webViewProvider) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(inAppInternal, "inAppInternal");
        Intrinsics.checkNotNullParameter(displayedIamRepository, "displayedIamRepository");
        Intrinsics.checkNotNullParameter(webViewProvider, "webViewProvider");
        this.f16468a = concurrentHandlerHolder;
        this.f16469b = timestampProvider;
        this.f16470c = inAppInternal;
        this.f16471d = displayedIamRepository;
        this.f16472e = webViewProvider;
    }

    @NotNull
    public final a a(@NotNull String campaignId, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        p163k4.e eVar = this.f16472e;
        Q2.a aVar = this.f16469b;
        a aVar2 = new a(aVar, eVar);
        Bundle bundle = new Bundle();
        bundle.putString("id", campaignId);
        bundle.putString("sid", str);
        bundle.putString("url", str2);
        bundle.putString("request_id", str3);
        aVar2.setArguments(bundle);
        a aVar3 = this.f16468a;
        aVar2.f16460s = p.g(new p052d4.b(aVar3, this.f16471d, aVar), new p052d4.c(aVar3, this.f16470c));
        return aVar2;
    }
}
