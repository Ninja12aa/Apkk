package Jb;

import com.medallia.digital.mobilesdk.C2606t1;
import com.medallia.digital.mobilesdk.S0;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SubscriptionObject.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LJb/h;", "", "", "id", "Lcom/onesignal/user/internal/backend/SubscriptionObjectType;", S0.f24292a, "token", "", "enabled", "", "notificationTypes", "sdk", "deviceModel", "deviceOS", "rooted", "netType", "carrier", "appVersion", "<init>", "(Ljava/lang/String;Lcom/onesignal/user/internal/backend/SubscriptionObjectType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final SubscriptionObjectType f3874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f3875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Boolean f3876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Integer f3877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f3878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f3879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f3880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Boolean f3881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Integer f3882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f3883k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f3884l;

    public h() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, C2606t1.f25308b, null);
    }

    public h(@Nullable String str, @Nullable SubscriptionObjectType subscriptionObjectType, @Nullable String str2, @Nullable Boolean bool, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable String str6, @Nullable String str7) {
        this.f3873a = str;
        this.f3874b = subscriptionObjectType;
        this.f3875c = str2;
        this.f3876d = bool;
        this.f3877e = num;
        this.f3878f = str3;
        this.f3879g = str4;
        this.f3880h = str5;
        this.f3881i = bool2;
        this.f3882j = num2;
        this.f3883k = str6;
        this.f3884l = str7;
    }

    public /* synthetic */ h(String str, SubscriptionObjectType subscriptionObjectType, String str2, Boolean bool, Integer num, String str3, String str4, String str5, Boolean bool2, Integer num2, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : subscriptionObjectType, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : bool2, (i10 & 512) != 0 ? null : num2, (i10 & 1024) != 0 ? null : str6, (i10 & 2048) == 0 ? str7 : null);
    }
}
