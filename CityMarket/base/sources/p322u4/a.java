package p322u4;

import N3.k;
import Y3.c;
import androidx.datastore.preferences.protobuf.C1443e;
import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p083f3.d;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileEngageSession.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/emarsys/mobileengage/session/MobileEngageSession;", "Lcom/emarsys/core/session/Session;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "sessionIdHolder", "Lcom/emarsys/mobileengage/session/SessionIdHolder;", "contactTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "mobileEngageRequestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "<init>", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/mobileengage/event/EventServiceInternal;Lcom/emarsys/mobileengage/session/SessionIdHolder;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/MobileEngageRequestContext;)V", "sessionStart", "", "Ljava/lang/Long;", "startSession", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "endSession", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements p003a3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Q2.a f36510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final R2.a f36511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f36512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b f36513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final i<String> f36514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final k f36515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Long f36516g;

    public a(@NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider, @NotNull c eventServiceInternal, @NotNull b sessionIdHolder, @NotNull i<String> contactTokenStorage, @NotNull k mobileEngageRequestContext) {
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        Intrinsics.checkNotNullParameter(contactTokenStorage, "contactTokenStorage");
        Intrinsics.checkNotNullParameter(mobileEngageRequestContext, "mobileEngageRequestContext");
        this.f36510a = timestampProvider;
        this.f36511b = uuidProvider;
        this.f36512c = eventServiceInternal;
        this.f36513d = sessionIdHolder;
        this.f36514e = contactTokenStorage;
        this.f36515f = mobileEngageRequestContext;
    }

    @Override // p003a3.a
    public final void a(@NotNull p304t2.a completionListener) {
        Intrinsics.checkNotNullParameter(completionListener, "completionListener");
        b bVar = this.f36513d;
        if (bVar.f36517a == null || this.f36516g == null || this.f36515f.f4993a == null) {
            String str = this.f36514e.get();
            if (str == null || str.length() == 0) {
                return;
            }
            d.a.c(d.f27256h, new p098g3.k(getClass(), "endSession", null, C1443e.r("cause", "StartSession has to be called first!")));
            return;
        }
        this.f36510a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l9 = this.f36516g;
        Intrinsics.c(l9);
        this.f36512c.g("session:end", C1443e.r("duration", String.valueOf(jCurrentTimeMillis - l9.longValue())), completionListener);
        bVar.f36517a = null;
        this.f36516g = null;
    }

    @Override // p003a3.a
    public final void b(@NotNull p304t2.a completionListener) {
        Intrinsics.checkNotNullParameter(completionListener, "completionListener");
        String str = this.f36514e.get();
        if (str == null || str.length() == 0 || this.f36515f.f4993a == null) {
            return;
        }
        this.f36511b.getClass();
        this.f36513d.f36517a = R2.a.a();
        this.f36510a.getClass();
        this.f36516g = Long.valueOf(System.currentTimeMillis());
        this.f36512c.g("session:start", null, completionListener);
    }
}
