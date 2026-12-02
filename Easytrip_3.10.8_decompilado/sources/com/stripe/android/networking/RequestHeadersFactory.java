package com.stripe.android.networking;

import android.system.Os;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.stripe.android.ApiVersion;
import com.stripe.android.AppInfo;
import com.stripe.android.Stripe;
import com.stripe.android.core.networking.StripeRequest;
import com.stripe.android.networking.ApiRequest;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: RequestHeadersFactory.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00142\u00020\u0001:\u0006\u0011\u0012\u0013\u0014\u0015\u0016B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004J\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004R\u001e\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0003\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory;", "", "()V", "extraHeaders", "", "", "getExtraHeaders", "()Ljava/util/Map;", "postHeaders", "getPostHeaders", "setPostHeaders", "(Ljava/util/Map;)V", "userAgent", "getUserAgent", "()Ljava/lang/String;", "create", "createPostHeader", "Analytics", "Api", "BasePaymentApiHeadersFactory", "Companion", "FileUpload", "FraudDetection", "Lcom/stripe/android/networking/RequestHeadersFactory$BasePaymentApiHeadersFactory;", "Lcom/stripe/android/networking/RequestHeadersFactory$FraudDetection;", "Lcom/stripe/android/networking/RequestHeadersFactory$Analytics;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class RequestHeadersFactory {
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_ACCEPT_CHARSET = "Accept-Charset";
    public static final String HEADER_ACCEPT_LANGUAGE = "Accept-Language";
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_IDEMPOTENCY_KEY = "Idempotency-Key";
    public static final String HEADER_STRIPE_ACCOUNT = "Stripe-Account";
    public static final String HEADER_STRIPE_LIVEMODE = "Stripe-Livemode";
    public static final String HEADER_STRIPE_VERSION = "Stripe-Version";
    public static final String HEADER_USER_AGENT = "User-Agent";
    private Map<String, String> postHeaders;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String CHARSET = Charsets.UTF_8.name();

    public /* synthetic */ RequestHeadersFactory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    protected abstract Map<String, String> getExtraHeaders();

    protected abstract String getUserAgent();

    private RequestHeadersFactory() {
        this.postHeaders = MapsKt.emptyMap();
    }

    public final Map<String, String> create() {
        return MapsKt.plus(getExtraHeaders(), MapsKt.mapOf(TuplesKt.to("User-Agent", getUserAgent()), TuplesKt.to("Accept-Charset", CHARSET)));
    }

    public final Map<String, String> createPostHeader() {
        return getPostHeaders();
    }

    protected Map<String, String> getPostHeaders() {
        return this.postHeaders;
    }

    protected void setPostHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.postHeaders = map;
    }

    /* compiled from: RequestHeadersFactory.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory$BasePaymentApiHeadersFactory;", "Lcom/stripe/android/networking/RequestHeadersFactory;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/stripe/android/networking/ApiRequest$Options;", "appInfo", "Lcom/stripe/android/AppInfo;", "locale", "Ljava/util/Locale;", "apiVersion", "", "sdkVersion", "(Lcom/stripe/android/networking/ApiRequest$Options;Lcom/stripe/android/AppInfo;Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;)V", "extraHeaders", "", "getExtraHeaders", "()Ljava/util/Map;", "languageTag", "getLanguageTag", "()Ljava/lang/String;", "stripeClientUserAgentHeaderFactory", "Lcom/stripe/android/networking/StripeClientUserAgentHeaderFactory;", "userAgent", "getUserAgent", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static class BasePaymentApiHeadersFactory extends RequestHeadersFactory {
        public static final int $stable = 8;
        private final String apiVersion;
        private final AppInfo appInfo;
        private final Locale locale;
        private final ApiRequest.Options options;
        private final String sdkVersion;
        private final StripeClientUserAgentHeaderFactory stripeClientUserAgentHeaderFactory;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ BasePaymentApiHeadersFactory(ApiRequest.Options options, AppInfo appInfo, Locale locale, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(options, r2, locale, (i & 8) != 0 ? ApiVersion.INSTANCE.get$payments_core_release().getCode() : str, (i & 16) != 0 ? Stripe.VERSION : str2);
            AppInfo appInfo2 = (i & 2) != 0 ? null : appInfo;
            if ((i & 4) != 0) {
                locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BasePaymentApiHeadersFactory(ApiRequest.Options options, AppInfo appInfo, Locale locale, String apiVersion, String sdkVersion) {
            super(null);
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            this.options = options;
            this.appInfo = appInfo;
            this.locale = locale;
            this.apiVersion = apiVersion;
            this.sdkVersion = sdkVersion;
            this.stripeClientUserAgentHeaderFactory = new StripeClientUserAgentHeaderFactory(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        }

        private final String getLanguageTag() {
            String locale = this.locale.toString();
            Intrinsics.checkNotNullExpressionValue(locale, "locale.toString()");
            String replace$default = StringsKt.replace$default(locale, "_", "-", false, 4, (Object) null);
            if (StringsKt.isBlank(replace$default)) {
                return null;
            }
            return replace$default;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected String getUserAgent() {
            String userAgent$payments_core_release = RequestHeadersFactory.INSTANCE.getUserAgent$payments_core_release(this.sdkVersion);
            AppInfo appInfo = this.appInfo;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{userAgent$payments_core_release, appInfo == null ? null : appInfo.toUserAgent$payments_core_release()}), " ", null, null, 0, null, null, 62, null);
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected Map<String, String> getExtraHeaders() {
            Map emptyMap;
            Map plus = MapsKt.plus(MapsKt.mapOf(TuplesKt.to("Accept", "application/json"), TuplesKt.to(RequestHeadersFactory.HEADER_STRIPE_VERSION, this.apiVersion), TuplesKt.to("Authorization", Intrinsics.stringPlus("Bearer ", this.options.getApiKey$payments_core_release()))), this.stripeClientUserAgentHeaderFactory.create(this.appInfo));
            if (this.options.getApiKeyIsUserKey$payments_core_release()) {
                emptyMap = MapsKt.mapOf(TuplesKt.to(RequestHeadersFactory.HEADER_STRIPE_LIVEMODE, String.valueOf(true ^ Intrinsics.areEqual(Os.getenv(RequestHeadersFactory.HEADER_STRIPE_LIVEMODE), "false"))));
            } else {
                emptyMap = MapsKt.emptyMap();
            }
            Map plus2 = MapsKt.plus(plus, emptyMap);
            String stripeAccount$payments_core_release = this.options.getStripeAccount$payments_core_release();
            Map mapOf = stripeAccount$payments_core_release == null ? null : MapsKt.mapOf(TuplesKt.to(RequestHeadersFactory.HEADER_STRIPE_ACCOUNT, stripeAccount$payments_core_release));
            if (mapOf == null) {
                mapOf = MapsKt.emptyMap();
            }
            Map plus3 = MapsKt.plus(plus2, mapOf);
            String idempotencyKey$payments_core_release = this.options.getIdempotencyKey$payments_core_release();
            Map mapOf2 = idempotencyKey$payments_core_release == null ? null : MapsKt.mapOf(TuplesKt.to(RequestHeadersFactory.HEADER_IDEMPOTENCY_KEY, idempotencyKey$payments_core_release));
            if (mapOf2 == null) {
                mapOf2 = MapsKt.emptyMap();
            }
            Map plus4 = MapsKt.plus(plus3, mapOf2);
            String languageTag = getLanguageTag();
            Map mapOf3 = languageTag != null ? MapsKt.mapOf(TuplesKt.to("Accept-Language", languageTag)) : null;
            if (mapOf3 == null) {
                mapOf3 = MapsKt.emptyMap();
            }
            return MapsKt.plus(plus4, mapOf3);
        }
    }

    /* compiled from: RequestHeadersFactory.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory$Api;", "Lcom/stripe/android/networking/RequestHeadersFactory$BasePaymentApiHeadersFactory;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/stripe/android/networking/ApiRequest$Options;", "appInfo", "Lcom/stripe/android/AppInfo;", "locale", "Ljava/util/Locale;", "apiVersion", "", "sdkVersion", "(Lcom/stripe/android/networking/ApiRequest$Options;Lcom/stripe/android/AppInfo;Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;)V", "postHeaders", "", "getPostHeaders", "()Ljava/util/Map;", "setPostHeaders", "(Ljava/util/Map;)V", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Api extends BasePaymentApiHeadersFactory {
        public static final int $stable = 8;
        private Map<String, String> postHeaders;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ Api(ApiRequest.Options options, AppInfo appInfo, Locale locale, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(options, r2, locale, (i & 8) != 0 ? ApiVersion.INSTANCE.get$payments_core_release().getCode() : str, (i & 16) != 0 ? Stripe.VERSION : str2);
            AppInfo appInfo2 = (i & 2) != 0 ? null : appInfo;
            if ((i & 4) != 0) {
                locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Api(ApiRequest.Options options, AppInfo appInfo, Locale locale, String apiVersion, String sdkVersion) {
            super(options, appInfo, locale, apiVersion, sdkVersion);
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            this.postHeaders = MapsKt.mapOf(TuplesKt.to("Content-Type", StripeRequest.MimeType.Form + "; charset=" + ((Object) RequestHeadersFactory.INSTANCE.getCHARSET$payments_core_release())));
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected Map<String, String> getPostHeaders() {
            return this.postHeaders;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected void setPostHeaders(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.postHeaders = map;
        }
    }

    /* compiled from: RequestHeadersFactory.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fR&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000eX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory$FileUpload;", "Lcom/stripe/android/networking/RequestHeadersFactory$BasePaymentApiHeadersFactory;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/stripe/android/networking/ApiRequest$Options;", "appInfo", "Lcom/stripe/android/AppInfo;", "locale", "Ljava/util/Locale;", "apiVersion", "", "sdkVersion", "boundary", "(Lcom/stripe/android/networking/ApiRequest$Options;Lcom/stripe/android/AppInfo;Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "postHeaders", "", "getPostHeaders", "()Ljava/util/Map;", "setPostHeaders", "(Ljava/util/Map;)V", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class FileUpload extends BasePaymentApiHeadersFactory {
        public static final int $stable = 8;
        private Map<String, String> postHeaders;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ FileUpload(ApiRequest.Options options, AppInfo appInfo, Locale locale, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(options, r2, locale, (i & 8) != 0 ? ApiVersion.INSTANCE.get$payments_core_release().getCode() : str, (i & 16) != 0 ? Stripe.VERSION : str2, str3);
            AppInfo appInfo2 = (i & 2) != 0 ? null : appInfo;
            if ((i & 4) != 0) {
                locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileUpload(ApiRequest.Options options, AppInfo appInfo, Locale locale, String apiVersion, String sdkVersion, String boundary) {
            super(options, appInfo, locale, apiVersion, sdkVersion);
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            this.postHeaders = MapsKt.mapOf(TuplesKt.to("Content-Type", StripeRequest.MimeType.MultipartForm.getCode() + "; boundary=" + boundary));
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected Map<String, String> getPostHeaders() {
            return this.postHeaders;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected void setPostHeaders(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.postHeaders = map;
        }
    }

    /* compiled from: RequestHeadersFactory.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006X\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory$FraudDetection;", "Lcom/stripe/android/networking/RequestHeadersFactory;", "guid", "", "(Ljava/lang/String;)V", "extraHeaders", "", "getExtraHeaders", "()Ljava/util/Map;", "postHeaders", "getPostHeaders", "setPostHeaders", "(Ljava/util/Map;)V", "userAgent", "getUserAgent", "()Ljava/lang/String;", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class FraudDetection extends RequestHeadersFactory {
        public static final String HEADER_COOKIE = "Cookie";
        private final Map<String, String> extraHeaders;
        private Map<String, String> postHeaders;
        private final String userAgent;
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FraudDetection(String guid) {
            super(null);
            Intrinsics.checkNotNullParameter(guid, "guid");
            this.extraHeaders = MapsKt.mapOf(TuplesKt.to("Cookie", Intrinsics.stringPlus("m=", guid)));
            this.userAgent = RequestHeadersFactory.INSTANCE.getUserAgent$payments_core_release(Stripe.VERSION);
            this.postHeaders = MapsKt.mapOf(TuplesKt.to("Content-Type", StripeRequest.MimeType.Json + "; charset=" + ((Object) RequestHeadersFactory.INSTANCE.getCHARSET$payments_core_release())));
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected Map<String, String> getExtraHeaders() {
            return this.extraHeaders;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected String getUserAgent() {
            return this.userAgent;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected Map<String, String> getPostHeaders() {
            return this.postHeaders;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected void setPostHeaders(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.postHeaders = map;
        }
    }

    /* compiled from: RequestHeadersFactory.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory$Analytics;", "Lcom/stripe/android/networking/RequestHeadersFactory;", "()V", "extraHeaders", "", "", "getExtraHeaders", "()Ljava/util/Map;", "userAgent", "getUserAgent", "()Ljava/lang/String;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Analytics extends RequestHeadersFactory {
        public static final Analytics INSTANCE = new Analytics();
        private static final String userAgent = RequestHeadersFactory.INSTANCE.getUserAgent$payments_core_release(Stripe.VERSION);
        private static final Map<String, String> extraHeaders = MapsKt.emptyMap();
        public static final int $stable = 8;

        private Analytics() {
            super(null);
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected String getUserAgent() {
            return userAgent;
        }

        @Override // com.stripe.android.networking.RequestHeadersFactory
        protected Map<String, String> getExtraHeaders() {
            return extraHeaders;
        }
    }

    /* compiled from: RequestHeadersFactory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/stripe/android/networking/RequestHeadersFactory$Companion;", "", "()V", "CHARSET", "", "kotlin.jvm.PlatformType", "getCHARSET$payments_core_release", "()Ljava/lang/String;", "HEADER_ACCEPT", "HEADER_ACCEPT_CHARSET", "HEADER_ACCEPT_LANGUAGE", "HEADER_AUTHORIZATION", "HEADER_CONTENT_TYPE", "HEADER_IDEMPOTENCY_KEY", "HEADER_STRIPE_ACCOUNT", "HEADER_STRIPE_LIVEMODE", "HEADER_STRIPE_VERSION", "HEADER_USER_AGENT", "getUserAgent", "sdkVersion", "getUserAgent$payments_core_release", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ String getUserAgent$payments_core_release$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = Stripe.VERSION;
            }
            return companion.getUserAgent$payments_core_release(str);
        }

        public final String getUserAgent$payments_core_release(String sdkVersion) {
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            return Intrinsics.stringPlus("Stripe/v1 ", sdkVersion);
        }

        public final String getCHARSET$payments_core_release() {
            return RequestHeadersFactory.CHARSET;
        }
    }
}
