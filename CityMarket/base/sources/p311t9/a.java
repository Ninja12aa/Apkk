package p311t9;

import com.medallia.digital.mobilesdk.C2527f4;
import com.onesignal.user.internal.jwt.JwtRequirement;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p013ad.b;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0093\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR$\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR(\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R$\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR$\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR$\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR$\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR$\u0010/\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00102\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R$\u00105\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R$\u0010;\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010>\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R$\u0010A\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R$\u0010D\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u00108\"\u0004\bC\u0010:R$\u0010G\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R$\u0010J\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u00108\"\u0004\bI\u0010:R$\u0010M\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u00108\"\u0004\bL\u0010:R$\u0010P\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u00108\"\u0004\bO\u0010:R$\u0010S\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u00108\"\u0004\bR\u0010:R$\u0010V\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u00108\"\u0004\bU\u0010:R$\u0010Y\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u00108\"\u0004\bX\u0010:R$\u0010\\\u001a\u0002062\u0006\u0010\u0005\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u00108\"\u0004\b[\u0010:R(\u0010_\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b]\u0010\f\"\u0004\b^\u0010\u000eR(\u0010b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010\u000eR$\u0010e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\tR$\u0010k\u001a\u00020f2\u0006\u0010\u0005\u001a\u00020f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR(\u0010q\u001a\u0004\u0018\u00010l2\b\u0010\u0005\u001a\u0004\u0018\u00010l8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR$\u0010t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR$\u0010w\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR$\u0010z\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR$\u0010}\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR4\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\n0~2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0~8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u0010\f\"\u0005\b\u0085\u0001\u0010\u000eR\u0015\u0010\u008a\u0001\u001a\u00030\u0087\u00018F¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0015\u0010\u008e\u0001\u001a\u00030\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0015\u0010\u0092\u0001\u001a\u00030\u008f\u00018F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0094\u0001"}, d2 = {"Lt9/a;", "Li9/g;", "<init>", "()V", "", "value", "isInitializedWithRemote", "()Z", "setInitializedWithRemote", "(Z)V", "", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "appId", "getPushSubscriptionId", "h0", "pushSubscriptionId", "getApiUrl", "setApiUrl", "apiUrl", "getConsentRequired", "()Ljava/lang/Boolean;", "setConsentRequired", "(Ljava/lang/Boolean;)V", "consentRequired", "getConsentGiven", "setConsentGiven", "consentGiven", "getLocationShared", "setLocationShared", "locationShared", "getDisableGMSMissingPrompt", "setDisableGMSMissingPrompt", "disableGMSMissingPrompt", "getUserRejectedGMSUpdate", "setUserRejectedGMSUpdate", "userRejectedGMSUpdate", "getUnsubscribeWhenNotificationsDisabled", "setUnsubscribeWhenNotificationsDisabled", "unsubscribeWhenNotificationsDisabled", "", "getHttpTimeout", "()I", "setHttpTimeout", "(I)V", "httpTimeout", "getHttpGetTimeout", "setHttpGetTimeout", "httpGetTimeout", "getHttpRetryAfterParseFailFallback", "setHttpRetryAfterParseFailFallback", "httpRetryAfterParseFailFallback", "", "getSessionFocusTimeout", "()J", "setSessionFocusTimeout", "(J)V", "sessionFocusTimeout", "getOpRepoExecutionInterval", "setOpRepoExecutionInterval", "opRepoExecutionInterval", "getOpRepoPostWakeDelay", "setOpRepoPostWakeDelay", "opRepoPostWakeDelay", "getOpRepoPostCreateDelay", "setOpRepoPostCreateDelay", "opRepoPostCreateDelay", "getOpRepoPostCreateRetryUpTo", "setOpRepoPostCreateRetryUpTo", "opRepoPostCreateRetryUpTo", "getOpRepoBaseFailRetryBackoff", "setOpRepoBaseFailRetryBackoff", "opRepoBaseFailRetryBackoff", "getOpRepoMaxFailRetryBackoff", "setOpRepoMaxFailRetryBackoff", "opRepoMaxFailRetryBackoff", "getMaxRetryAfter", "setMaxRetryAfter", "maxRetryAfter", "getOpRepoAwaitTimeout", "setOpRepoAwaitTimeout", "opRepoAwaitTimeout", "getFetchIAMMinInterval", "setFetchIAMMinInterval", "fetchIAMMinInterval", "getForegroundFetchNotificationPermissionInterval", "setForegroundFetchNotificationPermissionInterval", "foregroundFetchNotificationPermissionInterval", "getBackgroundFetchNotificationPermissionInterval", "setBackgroundFetchNotificationPermissionInterval", "backgroundFetchNotificationPermissionInterval", "getGoogleProjectNumber", "setGoogleProjectNumber", "googleProjectNumber", "getDashboardSenderAppId", "setDashboardSenderAppId", "dashboardSenderAppId", "getEnterprise", "setEnterprise", "enterprise", "Lcom/onesignal/user/internal/jwt/JwtRequirement;", "getUseIdentityVerification$com_onesignal_core", "()Lcom/onesignal/user/internal/jwt/JwtRequirement;", "setUseIdentityVerification$com_onesignal_core", "(Lcom/onesignal/user/internal/jwt/JwtRequirement;)V", "useIdentityVerification", "Lorg/json/JSONArray;", "getNotificationChannels", "()Lorg/json/JSONArray;", "setNotificationChannels", "(Lorg/json/JSONArray;)V", "notificationChannels", "getFirebaseAnalytics", "setFirebaseAnalytics", "firebaseAnalytics", "getRestoreTTLFilter", "setRestoreTTLFilter", "restoreTTLFilter", "getReceiveReceiptEnabled", "setReceiveReceiptEnabled", "receiveReceiptEnabled", "getClearGroupOnSummaryClick", "setClearGroupOnSummaryClick", "clearGroupOnSummaryClick", "", "getSdkRemoteFeatureFlags", "()Ljava/util/List;", "setSdkRemoteFeatureFlags", "(Ljava/util/List;)V", "sdkRemoteFeatureFlags", "getSdkRemoteFeatureFlagMetadata", "setSdkRemoteFeatureFlagMetadata", "sdkRemoteFeatureFlagMetadata", "Lt9/d;", "getInfluenceParams", "()Lt9/d;", "influenceParams", "Lt9/c;", "getFcmParams", "()Lt9/c;", "fcmParams", "Lt9/e;", "getRemoteLoggingParams", "()Lt9/e;", "remoteLoggingParams", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends g {

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class A extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final A f36191a = new A();

        public A() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class B extends Lambda implements Function0<Object> {
        public B() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        @NotNull
        public final Object invoke() {
            return new e(a.this, "remoteLoggingParams");
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C f36193a = new C();

        public C() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class D extends Lambda implements Function0<List<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final D f36194a = new D();

        public D() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            return EmptyList.f31207a;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class E extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final E f36195a = new E();

        public E() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 30000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class F extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final F f36196a = new F();

        public F() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class G extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G f36197a = new G();

        public G() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: t9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lt9/a$a;", "", "<init>", "()V", "", "DEFAULT_TIMEOUT_MS", "J", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0466a {
        private C0466a() {
        }

        public /* synthetic */ C0466a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: t9.a$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigModel.kt */
    public /* synthetic */ class C3261b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36198a;

        static {
            int[] iArr = new int[JwtRequirement.values().length];
            try {
                iArr[JwtRequirement.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JwtRequirement.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JwtRequirement.REQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36198a = iArr;
        }
    }

    /* JADX INFO: renamed from: t9.a$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C3262c extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3262c f36199a = new C3262c();

        public C3262c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return "https://api.onesignal.com/";
        }
    }

    /* JADX INFO: renamed from: t9.a$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C3263d extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3263d f36200a = new C3263d();

        public C3263d() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(C2527f4.b.f24738d);
        }
    }

    /* JADX INFO: renamed from: t9.a$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C3264e extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3264e f36201a = new C3264e();

        public C3264e() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: t9.a$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C3265f extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3265f f36202a = new C3265f();

        public C3265f() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: t9.a$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C3266g extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3266g f36203a = new C3266g();

        public C3266g() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class h extends Lambda implements Function0<Object> {
        public h() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        @NotNull
        public final Object invoke() {
            return new c(a.this, "fcmParams");
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class i extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f36205a = new i();

        public i() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 30000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class j extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f36206a = new j();

        public j() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class k extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f36207a = new k();

        public k() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 1000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class l extends Lambda implements Function0<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f36208a = new l();

        public l() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Integer invoke() {
            return 60000;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class m extends Lambda implements Function0<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f36209a = new m();

        public m() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Integer invoke() {
            return 60;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class n extends Lambda implements Function0<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f36210a = new n();

        public n() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Integer invoke() {
            return 120000;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class o extends Lambda implements Function0<Object> {
        public o() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        @NotNull
        public final Object invoke() {
            return new d(a.this, "influenceParams");
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class p extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f36212a = new p();

        public p() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class q extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f36213a = new q();

        public q() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class r extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f36214a = new r();

        public r() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(C2527f4.b.f24737c);
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class s extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f36215a = new s();

        public s() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ String invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class t extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f36216a = new t();

        public t() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(C2527f4.b.f24736b);
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class u extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f36217a = new u();

        public u() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 5000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class v extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f36218a = new v();

        public v() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 5000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class w extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w f36219a = new w();

        public w() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 300000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class x extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f36220a = new x();

        public x() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 5000L;
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class y extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y f36221a = new y();

        public y() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(C2527f4.b.f24736b);
        }
    }

    /* JADX INFO: compiled from: ConfigModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class z extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f36222a = new z();

        public z() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Long invoke() {
            return 200L;
        }
    }

    static {
        new C0466a(null);
    }

    public a() {
        super(null, null, 3, null);
    }

    @NotNull
    public final String getApiUrl() {
        return P("apiUrl", C3262c.f36199a);
    }

    @NotNull
    public final String getAppId() {
        return P("appId", null);
    }

    public final long getBackgroundFetchNotificationPermissionInterval() {
        return I("backgroundFetchNotificationPermissionInterval", C3263d.f36200a);
    }

    public final boolean getClearGroupOnSummaryClick() {
        return D("clearGroupOnSummaryClick", C3264e.f36201a);
    }

    @Nullable
    public final Boolean getConsentGiven() {
        return g.K(this, "consentGiven");
    }

    @Nullable
    public final Boolean getConsentRequired() {
        return g.K(this, "consentRequired");
    }

    @Nullable
    public final String getDashboardSenderAppId() {
        return O("dashboardSenderAppId", null);
    }

    public final boolean getDisableGMSMissingPrompt() {
        return D("disableGMSMissingPrompt", C3265f.f36202a);
    }

    public final boolean getEnterprise() {
        return D("enterprise", C3266g.f36203a);
    }

    @NotNull
    public final c getFcmParams() {
        return (c) u("fcmParams", new h());
    }

    public final long getFetchIAMMinInterval() {
        return I("fetchIAMMinInterval", i.f36205a);
    }

    public final boolean getFirebaseAnalytics() {
        return D("firebaseAnalytics", j.f36206a);
    }

    public final long getForegroundFetchNotificationPermissionInterval() {
        return I("foregroundFetchNotificationPermissionInterval", k.f36207a);
    }

    @Nullable
    public final String getGoogleProjectNumber() {
        return O("googleProjectNumber", null);
    }

    public final int getHttpGetTimeout() {
        return H("httpGetTimeout", l.f36208a);
    }

    public final int getHttpRetryAfterParseFailFallback() {
        return H("httpRetryAfterParseFailFallback", m.f36209a);
    }

    public final int getHttpTimeout() {
        return H("httpTimeout", n.f36210a);
    }

    @NotNull
    public final d getInfluenceParams() {
        return (d) u("influenceParams", new o());
    }

    public final boolean getLocationShared() {
        return D("locationShared", q.f36213a);
    }

    public final long getMaxRetryAfter() {
        return I("maxRetryAfter", r.f36214a);
    }

    @Nullable
    public final JSONArray getNotificationChannels() {
        String strO = O("notificationChannels", s.f36215a);
        if (strO == null) {
            strO = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return new JSONArray(strO);
    }

    public final long getOpRepoAwaitTimeout() {
        return I("opRepoAwaitTimeout", t.f36216a);
    }

    public final long getOpRepoBaseFailRetryBackoff() {
        return I("opRepoBaseFailRetryBackoff", u.f36217a);
    }

    public final long getOpRepoExecutionInterval() {
        return I("opRepoExecutionInterval", v.f36218a);
    }

    public final long getOpRepoMaxFailRetryBackoff() {
        return I("opRepoMaxFailRetryBackoff", w.f36219a);
    }

    public final long getOpRepoPostCreateDelay() {
        return I("opRepoPostCreateDelay", x.f36220a);
    }

    public final long getOpRepoPostCreateRetryUpTo() {
        return I("opRepoPostCreateRetryUpTo", y.f36221a);
    }

    public final long getOpRepoPostWakeDelay() {
        return I("opRepoPostWakeDelay", z.f36222a);
    }

    @Nullable
    public final String getPushSubscriptionId() {
        return O("pushSubscriptionId", null);
    }

    public final boolean getReceiveReceiptEnabled() {
        return D("receiveReceiptEnabled", A.f36191a);
    }

    @NotNull
    public final e getRemoteLoggingParams() {
        return (e) u("remoteLoggingParams", new B());
    }

    public final boolean getRestoreTTLFilter() {
        return D("restoreTTLFilter", C.f36193a);
    }

    @Nullable
    public final String getSdkRemoteFeatureFlagMetadata() {
        return O("sdkRemoteFeatureFlagMetadata", null);
    }

    @NotNull
    public final List<String> getSdkRemoteFeatureFlags() {
        D d10 = D.f36194a;
        Intrinsics.checkNotNullParameter("sdkRemoteFeatureFlags", Constants.NAME);
        Intrinsics.checkNotNullParameter("sdkRemoteFeatureFlags", Constants.NAME);
        List<String> list = (List) J("sdkRemoteFeatureFlags", d10);
        Intrinsics.d(list, "null cannot be cast to non-null type kotlin.collections.List<T of com.onesignal.common.modeling.Model.getListProperty>");
        return list;
    }

    public final long getSessionFocusTimeout() {
        return I("sessionFocusTimeout", E.f36195a);
    }

    public final boolean getUnsubscribeWhenNotificationsDisabled() {
        return D("unsubscribeWhenNotificationsDisabled", F.f36196a);
    }

    @NotNull
    public final JwtRequirement getUseIdentityVerification$com_onesignal_core() {
        JwtRequirement.Companion companion = JwtRequirement.INSTANCE;
        Boolean boolK = g.K(this, "useIdentityVerification");
        companion.getClass();
        return JwtRequirement.Companion.a(boolK);
    }

    public final boolean getUserRejectedGMSUpdate() {
        return D("userRejectedGMSUpdate", G.f36197a);
    }

    public final void h0(@Nullable String str) {
        g.e0(this, "pushSubscriptionId", str, null, 12);
    }

    public final boolean isInitializedWithRemote() {
        return D("isInitializedWithRemote", p.f36212a);
    }

    @Override // p136i9.g
    @Nullable
    public final List<?> l(@NotNull String property, @NotNull JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        if (!property.equals("sdkRemoteFeatureFlags")) {
            return null;
        }
        b bVarB = C2979o.b();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String strOptString = jsonArray.optString(i10, "");
            Intrinsics.c(strOptString);
            if (!StringsKt.G(strOptString)) {
                bVarB.add(strOptString);
            }
        }
        return C2979o.a(bVarB);
    }

    @Override // p136i9.g
    @Nullable
    public final g n(@NotNull String property, @NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (property.equals("influenceParams")) {
            d dVar = new d(this, "influenceParams");
            dVar.Q(jsonObject);
            return dVar;
        }
        if (property.equals("fcmParams")) {
            c cVar = new c(this, "influenceParams");
            cVar.Q(jsonObject);
            return cVar;
        }
        if (!property.equals("remoteLoggingParams")) {
            return null;
        }
        e eVar = new e(this, "remoteLoggingParams");
        eVar.Q(jsonObject);
        return eVar;
    }
}
