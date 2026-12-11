package io.flutter.plugins.urllauncher;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class WebViewOptions {
    public static final Companion Companion = new Companion(null);
    private final boolean enableDomStorage;
    private final boolean enableJavaScript;
    private final Map<String, String> headers;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final WebViewOptions fromList(List<? extends Object> list) {
            boolean booleanValue = ((Boolean) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue();
            Object obj = list.get(1);
            l.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(2);
            l.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            return new WebViewOptions(booleanValue, booleanValue2, (Map) obj2);
        }

        private Companion() {
        }
    }

    public WebViewOptions(boolean z2, boolean z6, Map<String, String> headers) {
        l.f(headers, "headers");
        this.enableJavaScript = z2;
        this.enableDomStorage = z6;
        this.headers = headers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebViewOptions copy$default(WebViewOptions webViewOptions, boolean z2, boolean z6, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = webViewOptions.enableJavaScript;
        }
        if ((i5 & 2) != 0) {
            z6 = webViewOptions.enableDomStorage;
        }
        if ((i5 & 4) != 0) {
            map = webViewOptions.headers;
        }
        return webViewOptions.copy(z2, z6, map);
    }

    public final boolean component1() {
        return this.enableJavaScript;
    }

    public final boolean component2() {
        return this.enableDomStorage;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final WebViewOptions copy(boolean z2, boolean z6, Map<String, String> headers) {
        l.f(headers, "headers");
        return new WebViewOptions(z2, z6, headers);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(WebViewOptions.class)) {
            if (this == obj) {
                return true;
            }
            WebViewOptions webViewOptions = (WebViewOptions) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Boolean.valueOf(this.enableJavaScript), Boolean.valueOf(webViewOptions.enableJavaScript)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.enableDomStorage), Boolean.valueOf(webViewOptions.enableDomStorage)) && messagesPigeonUtils.deepEquals(this.headers, webViewOptions.headers)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getEnableDomStorage() {
        return this.enableDomStorage;
    }

    public final boolean getEnableJavaScript() {
        return this.enableJavaScript;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public int hashCode() {
        int hashCode = WebViewOptions.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.enableJavaScript))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.enableDomStorage))) * 31) + messagesPigeonUtils.deepHash(this.headers);
    }

    public final List<Object> toList() {
        return G4.l.f(Boolean.valueOf(this.enableJavaScript), Boolean.valueOf(this.enableDomStorage), this.headers);
    }

    public String toString() {
        return "WebViewOptions(enableJavaScript=" + this.enableJavaScript + ", enableDomStorage=" + this.enableDomStorage + ", headers=" + this.headers + ")";
    }
}
