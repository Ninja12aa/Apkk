package p361wb;

import com.appsflyer.attribution.RequestError;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationSummaryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", l = {46, RequestError.RESPONSE_CODE_FAILURE, AuthenticationHandler.MIN_API_VERSION, 69, 83}, m = "internalUpdateSummaryNotificationAfterChildRemoved")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f36892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f36893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f36894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f36897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f36898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36899h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f36898g = eVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36897f = obj;
        this.f36899h |= Integer.MIN_VALUE;
        return this.f36898g.d(null, false, this);
    }
}
