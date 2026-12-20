package Y7;

import com.google.firebase.sessions.LogEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LY7/b;", "", "", "appId", "deviceModel", "sessionSdkVersion", "osVersion", "Lcom/google/firebase/sessions/LogEnvironment;", "logEnvironment", "LY7/a;", "androidAppInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/LogEnvironment;LY7/a;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1280b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f9986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f9987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f9988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LogEnvironment f9989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C1279a f9990f;

    public C1280b(@NotNull String appId, @NotNull String deviceModel, @NotNull String sessionSdkVersion, @NotNull String osVersion, @NotNull LogEnvironment logEnvironment, @NotNull C1279a androidAppInfo) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f9985a = appId;
        this.f9986b = deviceModel;
        this.f9987c = sessionSdkVersion;
        this.f9988d = osVersion;
        this.f9989e = logEnvironment;
        this.f9990f = androidAppInfo;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1280b)) {
            return false;
        }
        C1280b c1280b = (C1280b) obj;
        return Intrinsics.a(this.f9985a, c1280b.f9985a) && Intrinsics.a(this.f9986b, c1280b.f9986b) && Intrinsics.a(this.f9987c, c1280b.f9987c) && Intrinsics.a(this.f9988d, c1280b.f9988d) && this.f9989e == c1280b.f9989e && Intrinsics.a(this.f9990f, c1280b.f9990f);
    }

    public final int hashCode() {
        return this.f9990f.hashCode() + ((this.f9989e.hashCode() + p183l7.i.a(p183l7.i.a(p183l7.i.a(this.f9985a.hashCode() * 31, 31, this.f9986b), 31, this.f9987c), 31, this.f9988d)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ApplicationInfo(appId=" + this.f9985a + ", deviceModel=" + this.f9986b + ", sessionSdkVersion=" + this.f9987c + ", osVersion=" + this.f9988d + ", logEnvironment=" + this.f9989e + ", androidAppInfo=" + this.f9990f + ')';
    }
}
