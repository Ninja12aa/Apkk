package Y7;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LY7/N;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "eventTimestampUs", "LY7/g;", "dataCollectionStatus", "firebaseInstallationId", "firebaseAuthenticationToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLY7/g;Ljava/lang/String;Ljava/lang/String;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f9955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C1285g f9958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f9959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f9960g;

    public N(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10, @NotNull C1285g dataCollectionStatus, @NotNull String firebaseInstallationId, @NotNull String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f9954a = sessionId;
        this.f9955b = firstSessionId;
        this.f9956c = i10;
        this.f9957d = j10;
        this.f9958e = dataCollectionStatus;
        this.f9959f = firebaseInstallationId;
        this.f9960g = firebaseAuthenticationToken;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n10 = (N) obj;
        return Intrinsics.a(this.f9954a, n10.f9954a) && Intrinsics.a(this.f9955b, n10.f9955b) && this.f9956c == n10.f9956c && this.f9957d == n10.f9957d && Intrinsics.a(this.f9958e, n10.f9958e) && Intrinsics.a(this.f9959f, n10.f9959f) && Intrinsics.a(this.f9960g, n10.f9960g);
    }

    public final int hashCode() {
        return this.f9960g.hashCode() + p183l7.i.a((this.f9958e.hashCode() + B.l.h(this.f9957d, p183l7.h.e(this.f9956c, p183l7.i.a(this.f9954a.hashCode() * 31, 31, this.f9955b), 31), 31)) * 31, 31, this.f9959f);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f9954a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f9955b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f9956c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f9957d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f9958e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f9959f);
        sb2.append(", firebaseAuthenticationToken=");
        return p183l7.h.h(sb2, this.f9960g, ')');
    }
}
