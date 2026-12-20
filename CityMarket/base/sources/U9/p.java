package U9;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.onesignal.features.RemoteFeatureFlagsUnavailableReason;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteFeatureFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB9\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LU9/p;", "", "", "isSuccess", "LU9/q;", "result", "Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;", Constants.REASON, "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "bodySnippet", "<init>", "(ZLU9/q;Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;Ljava/lang/Integer;Ljava/lang/String;)V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f8372f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final q f8374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final RemoteFeatureFlagsUnavailableReason f8375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f8376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f8377e;

    /* JADX INFO: compiled from: RemoteFeatureFlags.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LU9/p$a;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static p a(@NotNull RemoteFeatureFlagsUnavailableReason reason, @Nullable Integer num, @Nullable String str) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new p(false, null, reason, num, str, null);
        }
    }

    private p(boolean z10, q qVar, RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason, Integer num, String str) {
        this.f8373a = z10;
        this.f8374b = qVar;
        this.f8375c = remoteFeatureFlagsUnavailableReason;
        this.f8376d = num;
        this.f8377e = str;
    }

    public /* synthetic */ p(boolean z10, q qVar, RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason, Integer num, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, qVar, remoteFeatureFlagsUnavailableReason, num, str);
    }
}
