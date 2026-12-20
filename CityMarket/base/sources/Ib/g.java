package Ib;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogoutHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0011B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LIb/g;", "", "LPb/b;", "identityModelStore", "LIb/m;", "userSwitcher", "LE9/c;", "operationRepo", "Lt9/a;", "configModel", "LYb/e;", "subscriptionModelStore", "Lu9/d;", "identityVerificationService", "lock", "<init>", "(LPb/b;LIb/m;LE9/c;Lt9/a;LYb/e;Lu9/d;Ljava/lang/Object;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Pb.b f3165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m f3166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final E9.c f3167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.a f3168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Yb.e f3169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p327u9.d f3170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Object f3171g;

    /* JADX INFO: compiled from: LogoutHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LIb/g$a;", "", "", "appId", "newOnesignalId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f3172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f3173b;

        public a(@NotNull String appId, @NotNull String newOnesignalId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(newOnesignalId, "newOnesignalId");
            this.f3172a = appId;
            this.f3173b = newOnesignalId;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f3172a, aVar.f3172a) && Intrinsics.a(this.f3173b, aVar.f3173b);
        }

        public final int hashCode() {
            return this.f3173b.hashCode() + (this.f3172a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LogoutEnqueueContext(appId=");
            sb2.append(this.f3172a);
            sb2.append(", newOnesignalId=");
            return p183l7.h.h(sb2, this.f3173b, ')');
        }
    }

    public g(@NotNull Pb.b identityModelStore, @NotNull m userSwitcher, @NotNull E9.c operationRepo, @NotNull p311t9.a configModel, @NotNull Yb.e subscriptionModelStore, @NotNull p327u9.d identityVerificationService, @NotNull Object lock) {
        Intrinsics.checkNotNullParameter(identityModelStore, "identityModelStore");
        Intrinsics.checkNotNullParameter(userSwitcher, "userSwitcher");
        Intrinsics.checkNotNullParameter(operationRepo, "operationRepo");
        Intrinsics.checkNotNullParameter(configModel, "configModel");
        Intrinsics.checkNotNullParameter(subscriptionModelStore, "subscriptionModelStore");
        Intrinsics.checkNotNullParameter(identityVerificationService, "identityVerificationService");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.f3165a = identityModelStore;
        this.f3166b = userSwitcher;
        this.f3167c = operationRepo;
        this.f3168d = configModel;
        this.f3169e = subscriptionModelStore;
        this.f3170f = identityVerificationService;
        this.f3171g = lock;
    }
}
