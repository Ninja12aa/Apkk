package Yb;

import com.medallia.digital.mobilesdk.S0;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SubscriptionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR$\u0010\u0017\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u00020$2\u0006\u0010\f\u001a\u00020$8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010,\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R$\u0010/\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R$\u00102\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R$\u00105\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"¨\u00066"}, d2 = {"LYb/d;", "Li9/g;", "<init>", "()V", "", "e", "Z", "getRemoteDisableClearedByUser", "()Z", "setRemoteDisableClearedByUser", "(Z)V", "remoteDisableClearedByUser", "value", "getOptedIn", "l0", "optedIn", "isDisabledInternally", "setDisabledInternally", "", "getRemoteDisabledReason", "()I", "setRemoteDisabledReason", "(I)V", "remoteDisabledReason", "Lcom/onesignal/user/internal/subscriptions/SubscriptionType;", "getType", "()Lcom/onesignal/user/internal/subscriptions/SubscriptionType;", "o0", "(Lcom/onesignal/user/internal/subscriptions/SubscriptionType;)V", S0.f24292a, "", "getAddress", "()Ljava/lang/String;", "h0", "(Ljava/lang/String;)V", "address", "Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "getStatus", "()Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "n0", "(Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;)V", "status", "getSdk", "m0", "sdk", "getDeviceOS", "k0", "deviceOS", "getCarrier", "j0", "carrier", "getAppVersion", "i0", "appVersion", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public volatile boolean remoteDisableClearedByUser;

    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10125a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return "";
        }
    }

    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10126a = new b();

        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return "";
        }
    }

    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10127a = new c();

        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return "";
        }
    }

    /* JADX INFO: renamed from: Yb.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C0140d extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0140d f10128a = new C0140d();

        public C0140d() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class e extends Lambda implements Function0<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10129a = new e();

        public e() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Integer invoke() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class f extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10130a = new f();

        public f() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return "";
        }
    }

    public d() {
        super(null, null, 3, null);
    }

    @NotNull
    public final String getAddress() {
        return P("address", null);
    }

    @NotNull
    public final String getAppVersion() {
        return P("appVersion", a.f10125a);
    }

    @NotNull
    public final String getCarrier() {
        return P("carrier", b.f10126a);
    }

    @NotNull
    public final String getDeviceOS() {
        return P("deviceOS", c.f10127a);
    }

    public final boolean getOptedIn() {
        return D("optedIn", null);
    }

    public final boolean getRemoteDisableClearedByUser() {
        return this.remoteDisableClearedByUser;
    }

    public final int getRemoteDisabledReason() {
        return H("remoteDisabledReason", e.f10129a);
    }

    @NotNull
    public final String getSdk() {
        return P("sdk", f.f10130a);
    }

    @NotNull
    public final SubscriptionStatus getStatus() {
        Intrinsics.checkNotNullParameter("status", Constants.NAME);
        Enum r10 = null;
        if (!this.data.containsKey("status")) {
            SubscriptionStatus subscriptionStatus = SubscriptionStatus.SUBSCRIBED;
            a0("status", subscriptionStatus != null ? subscriptionStatus.toString() : null, "NORMAL", false);
        }
        Object objJ = J("status", null);
        if (objJ != null) {
            if (objJ instanceof SubscriptionStatus) {
                r10 = (Enum) objJ;
            } else if (objJ instanceof String) {
                for (Enum r11 : SubscriptionStatus.values()) {
                    if (Intrinsics.a(r11.name(), objJ)) {
                        r10 = r11;
                        break;
                    }
                }
            } else {
                r10 = (SubscriptionStatus) objJ;
            }
        }
        SubscriptionStatus subscriptionStatus2 = (SubscriptionStatus) r10;
        return subscriptionStatus2 == null ? SubscriptionStatus.SUBSCRIBED : subscriptionStatus2;
    }

    @NotNull
    public final SubscriptionType getType() {
        Enum r10 = null;
        Object objJ = J(S0.f24292a, null);
        if (objJ != null) {
            if (objJ instanceof SubscriptionType) {
                r10 = (Enum) objJ;
            } else if (objJ instanceof String) {
                for (Enum r11 : SubscriptionType.values()) {
                    if (Intrinsics.a(r11.name(), objJ)) {
                        r10 = r11;
                        break;
                    }
                }
            } else {
                r10 = (SubscriptionType) objJ;
            }
        }
        if (r10 != null) {
            return (SubscriptionType) r10;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    public final void h0(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        g.f0(this, "address", value, null, 12);
    }

    public final void i0(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        g.f0(this, "appVersion", value, null, 12);
    }

    public final boolean isDisabledInternally() {
        return D("isDisabledInternally", C0140d.f10128a);
    }

    public final void j0(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        g.f0(this, "carrier", value, null, 12);
    }

    public final void k0(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        g.f0(this, "deviceOS", value, null, 12);
    }

    public final void l0(boolean z10) {
        g.V(this, "optedIn", z10, null, false, 12);
    }

    public final void m0(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        g.f0(this, "sdk", value, null, 12);
    }

    public final void n0(@NotNull SubscriptionStatus value) {
        Intrinsics.checkNotNullParameter(value, "value");
        a0("status", value.toString(), "NORMAL", false);
    }

    public final void o0(@NotNull SubscriptionType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        a0(S0.f24292a, value.toString(), "NORMAL", false);
    }
}
