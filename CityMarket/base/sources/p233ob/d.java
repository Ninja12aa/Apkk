package p233ob;

import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IPushTokenManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lob/d;", "", "", "token", "Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "status", "<init>", "(Ljava/lang/String;Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f33998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SubscriptionStatus f33999b;

    public d(@Nullable String str, @NotNull SubscriptionStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f33998a = str;
        this.f33999b = status;
    }
}
