package C1;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebViewFeatureInternal.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnsafeOptInUsageError"})
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1.a.d f954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1.a.i f955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1.a.d f956c;

    /* JADX INFO: compiled from: WebViewFeatureInternal.java */
    public class a extends C1.a.j {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Pattern f957d;

        public a(String str, String str2) {
            super(str, str2);
            this.f957d = Pattern.compile("\\A\\d+");
        }

        @Override // C1.a
        public final boolean c() {
            boolean zC = super.c();
            if (!zC || Build.VERSION.SDK_INT >= 29) {
                return zC;
            }
            int i10 = B1.c.f357a;
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage == null) {
                return false;
            }
            Matcher matcher = this.f957d.matcher(currentWebViewPackage.versionName);
            return matcher.find() && Integer.parseInt(currentWebViewPackage.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* JADX INFO: compiled from: WebViewFeatureInternal.java */
    public class b extends C1.a.d {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean c() {
            if (!super.c()) {
                return false;
            }
            int i10 = B1.c.f357a;
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage == null) {
                return false;
            }
            return (Build.VERSION.SDK_INT >= 28 ? p286s0.a.b(currentWebViewPackage) : (long) currentWebViewPackage.versionCode) >= 636700000;
        }
    }

    /* JADX INFO: compiled from: WebViewFeatureInternal.java */
    public class c extends C1.a.d {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean c() {
            if (!super.c() || !B1.d.a("MULTI_PROCESS")) {
                return false;
            }
            int i10 = B1.c.f357a;
            if (h.f954a.c()) {
                return i.b.f959a.getStatics().isMultiProcessEnabled();
            }
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
    }

    /* JADX INFO: compiled from: WebViewFeatureInternal.java */
    public class d extends C1.a.d {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // C1.a
        public final boolean c() {
            if (B1.d.a("MULTI_PROFILE")) {
                return super.c();
            }
            return false;
        }
    }

    static {
        new C1.a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
        new C1.a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
        new C1.a.f("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
        new C1.a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
        new C1.a.g("START_SAFE_BROWSING", "START_SAFE_BROWSING");
        new C1.a.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");
        new C1.a.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
        new C1.a.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
        new C1.a.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
        new C1.a.g("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
        new C1.a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
        new C1.a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
        new C1.a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
        new C1.a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
        new C1.a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
        new C1.a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
        new C1.a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
        new C1.a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
        new C1.a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
        new C1.a.g("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
        new C1.a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
        new C1.a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
        new C1.a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
        new C1.a.g("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
        new C1.a.g("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
        new C1.a.g("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
        new C1.a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
        new C1.a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
        new C1.a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
        new C1.a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
        new C1.a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
        new C1.a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
        new C1.a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
        new C1.a.f("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
        new C1.a.f("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
        new C1.a.i("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
        new C1.a.i("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
        new C1.a.h("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
        new e.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
        new e.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
        new e.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
        new C1.a.i("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
        new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        new C1.a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
        f954a = new C1.a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
        f955b = new C1.a.i("FORCE_DARK", "FORCE_DARK");
        new C1.a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
        new C1.a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
        new C1.a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
        new C1.a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
        new C1.a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
        new C1.a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
        new C1.a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");
        new C1.a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
        new C1.a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");
        new b("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");
        new c("MULTI_PROFILE", "MULTI_PROFILE");
        new C1.a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
        new C1.a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
        new C1.a.d("MUTE_AUDIO", "MUTE_AUDIO");
        new C1.a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");
        new C1.a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");
        new C1.a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");
        new C1.a.d("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");
        new C1.a.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3");
        new C1.a.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4");
        new C1.a.d("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");
        new d("PREFETCH_URL_V5", "PREFETCH_URL_V5");
        new C1.a.e("ASYNC_WEBVIEW_STARTUP_V2");
        new C1.a.e("ASYNC_WEBVIEW_STARTUP");
        new C1.a.e("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
        new C1.a.d("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");
        new C1.a.d("PRERENDER_URL_V2", "PRERENDER_URL_V3");
        new C1.a.d("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");
        new C1.a.d("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1");
        new C1.a.d("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1");
        new C1.a.d("SAVE_STATE", "SAVE_STATE");
        new C1.a.d("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR");
        new C1.a.d("NAVIGATION_LISTENER", "PAGE_GET_URL");
        new C1.a.d("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");
        f956c = new C1.a.d("PAYMENT_REQUEST", "PAYMENT_REQUEST");
        new C1.a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");
        new C1.a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2");
        new C1.a.d("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");
        new C1.a.d("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");
        new C1.a.d("ORIGIN_MATCHED_HEADERS", "EXTRA_HEADER_FOR_ORIGINS");
        new C1.a.d("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");
        new e.a("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");
        new e.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
        new e.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
        new C1.a.d("PRECONNECT", "PRECONNECT");
        new C1.a.d("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");
        new C1.a.d("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");
        new C1.a.d("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD");
    }

    private h() {
    }
}
