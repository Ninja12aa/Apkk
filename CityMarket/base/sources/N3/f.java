package N3;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultMobileEngageInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J9\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0012J\u0017\u0010 \u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0010¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/emarsys/mobileengage/DefaultMobileEngageInternal;", "Lcom/emarsys/mobileengage/MobileEngageInternal;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "session", "Lcom/emarsys/mobileengage/session/MobileEngageSession;", "sessionIdHolder", "Lcom/emarsys/mobileengage/session/SessionIdHolder;", "<init>", "(Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/session/MobileEngageSession;Lcom/emarsys/mobileengage/session/SessionIdHolder;)V", "setContact", "", "contactFieldId", "", "contactFieldValue", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/emarsys/core/api/result/CompletionListener;)V", "setAuthenticatedContact", "openIdToken", "doSetContact", "idToken", "doSetContact$mobile_engage_release", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/emarsys/core/api/result/CompletionListener;)V", "clearContact", "hasContactToken", "", "doClearContact", "doClearContact$mobile_engage_release", "resetContext", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final U2.b f4986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p242p4.a f4987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final k f4988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p322u4.a f4989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p322u4.b f4990e;

    public f(@NotNull U2.b requestManager, @NotNull p242p4.a requestModelFactory, @NotNull k requestContext, @NotNull p322u4.a session, @NotNull p322u4.b sessionIdHolder) {
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        this.f4986a = requestManager;
        this.f4987b = requestModelFactory;
        this.f4988c = requestContext;
        this.f4989d = session;
        this.f4990e = sessionIdHolder;
    }

    @Override // N3.j
    public final void a(@Nullable Integer num, @Nullable String str, @Nullable p321u3.b bVar) {
        k kVar = this.f4988c;
        if (Intrinsics.a(kVar.f5003k.get(), str) && Intrinsics.a(kVar.f4994b, num)) {
            bVar.a(null);
            return;
        }
        d(num, str, null, bVar);
        String str2 = this.f4990e.f36517a;
        p322u4.a aVar = this.f4989d;
        if (str2 != null && str2.length() != 0) {
            aVar.a(new c(0));
        }
        aVar.b(new d());
    }

    @Override // N3.j
    public final void b(@Nullable p304t2.a aVar) {
        k kVar = this.f4988c;
        String str = kVar.f5000h.get();
        if (str != null && str.length() != 0 && !kVar.a()) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        String str2 = this.f4990e.f36517a;
        if (str2 == null || str2.length() == 0) {
            c(aVar);
        } else {
            this.f4989d.a(new a(0, this, aVar));
        }
    }

    public final void c(@Nullable p304t2.a aVar) {
        k kVar = this.f4988c;
        kVar.f5001i.remove();
        kVar.f5000h.remove();
        kVar.f5002j.remove();
        kVar.f4995c = null;
        kVar.f5003k.set(null);
        kVar.f4994b = null;
        d(null, null, null, new b(0, aVar, this));
    }

    public final void d(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable p304t2.a aVar) {
        k kVar = this.f4988c;
        kVar.f4994b = num;
        kVar.f5003k.set(str);
        kVar.f4995c = str2;
        try {
            this.f4986a.a(this.f4987b.d(num, str), aVar);
        } catch (IllegalArgumentException e10) {
            aVar.a(e10);
        }
    }
}
