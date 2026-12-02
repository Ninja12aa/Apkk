package zendesk.chat;

import android.os.Build;
import java.io.IOException;
import java.util.Locale;
import javax.inject.Inject;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes3.dex */
class UserAgentAndClientHeadersInterceptor implements Interceptor {
    private static final String USER_AGENT_HEADER_KEY = "User-Agent";
    private static final String USER_AGENT_HEADER_TEMPLATE = "Zendesk-SDK/%s Android/%d Variant/%s";
    private static final String VARIANT = "Chat";
    private static final String X_ZENDESK_CLIENT_HEADER_NAME = "X-Zendesk-Client";
    private static final String X_ZENDESK_CLIENT_HEADER_VALUE_FORMAT = "mobile/android/sdk/%s";
    private static final String X_ZENDESK_CLIENT_VERSION_HEADER_NAME = "X-Zendesk-Client-Version";
    private final String version = "3.1.0";
    private final String userAgent = String.format(Locale.US, USER_AGENT_HEADER_TEMPLATE, "3.1.0", Integer.valueOf(Build.VERSION.SDK_INT), VARIANT);
    private final String zendeskClient = String.format(Locale.US, X_ZENDESK_CLIENT_HEADER_VALUE_FORMAT, VARIANT.toLowerCase());

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public UserAgentAndClientHeadersInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder newBuilder = chain.request().newBuilder();
        newBuilder.removeHeader("User-Agent");
        newBuilder.addHeader("User-Agent", this.userAgent);
        newBuilder.removeHeader(X_ZENDESK_CLIENT_HEADER_NAME);
        newBuilder.addHeader(X_ZENDESK_CLIENT_HEADER_NAME, this.zendeskClient);
        newBuilder.removeHeader(X_ZENDESK_CLIENT_VERSION_HEADER_NAME);
        newBuilder.addHeader(X_ZENDESK_CLIENT_VERSION_HEADER_NAME, this.version);
        return chain.proceed(newBuilder.build());
    }
}
