package p281rb;

import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IPushRegistrator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: rb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IPushRegistrator.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lrb/a$a;", "", "", "id", "Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "status", "", "isExistingTokenInvalid", "<init>", "(Ljava/lang/String;Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;Z)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0451a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f35671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final SubscriptionStatus f35672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f35673c;

        public C0451a(@Nullable String str, @NotNull SubscriptionStatus status, boolean z10) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.f35671a = str;
            this.f35672b = status;
            this.f35673c = z10;
        }

        public /* synthetic */ C0451a(String str, SubscriptionStatus subscriptionStatus, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, subscriptionStatus, (i10 & 4) != 0 ? false : z10);
        }
    }

    @Nullable
    Object b(@NotNull b<? super C0451a> bVar);
}
