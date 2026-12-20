package p390y9;

import com.onesignal.debug.LogLevel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;
import p374x9.b;

/* JADX INFO: compiled from: FidEnv.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ly9/d;", "Lx9/b;", "Ln9/e;", "_applicationService", "Lt9/b;", "_configModelStore", "<init>", "(Ln9/e;Lt9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f37899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f37900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f37902d;

    /* JADX INFO: compiled from: FidEnv.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ly9/a;", "invoke", "()Ly9/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function0<p390y9.a> {
        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p390y9.a invoke() {
            return new p390y9.a(d.this.f37899a.f());
        }
    }

    public d(@NotNull e _applicationService, @NotNull p311t9.b _configModelStore) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f37899a = _applicationService;
        this.f37900b = _configModelStore;
        this.f37901c = m.b(new a());
        this.f37902d = new AtomicBoolean(false);
    }

    @Override // p374x9.b
    @NotNull
    public final String a() {
        try {
            p311t9.a aVarF = this.f37900b.f();
            boolean zIsInitializedWithRemote = aVarF.isInitializedWithRemote();
            String appId = aVarF.getAppId();
            String dashboardSenderAppId = aVarF.getDashboardSenderAppId();
            String googleProjectNumber = aVarF.getGoogleProjectNumber();
            Intrinsics.checkNotNullParameter(appId, "appId");
            if (!zIsInitializedWithRemote || !Intrinsics.a(dashboardSenderAppId, appId)) {
                googleProjectNumber = null;
            }
            String strA = ((p390y9.a) this.f37901c.getValue()).a(googleProjectNumber).a();
            if (!this.f37902d.compareAndSet(false, true)) {
                return strA;
            }
            S9.a.b("HttpClient: OneSignal-Fid-Env " + strA);
            return strA;
        } catch (Throwable th) {
            S9.a aVar = S9.a.f7866a;
            Intrinsics.checkNotNullParameter("HttpClient: OneSignal-Fid-Env probe failed", "message");
            S9.a.g(LogLevel.DEBUG, "HttpClient: OneSignal-Fid-Env probe failed", th);
            return "";
        }
    }
}
