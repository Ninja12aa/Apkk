package Q4;

import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BrowserConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bBM\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration;", "", "prefersExternalBrowser", "", "prefersDefaultBrowser", "fallbackCustomTabPackages", "", "", "headers", "", "sessionPackageName", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;)V", "getPrefersExternalBrowser", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPrefersDefaultBrowser", "getFallbackCustomTabPackages", "()Ljava/util/Set;", "getHeaders", "()Ljava/util/Map;", "getSessionPackageName", "()Ljava/lang/String;", "getAdditionalCustomTabs", "Lcom/droibit/android/customtabs/launcher/CustomTabsPackageProvider;", "context", "Landroid/content/Context;", "Builder", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Boolean f6121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Boolean f6122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Set<String> f6123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f6124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f6125e;

    /* JADX INFO: renamed from: Q4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BrowserConfiguration.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\u00020\u00002\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fJ\u0015\u0010\u0010\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0013\u001a\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u001c\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0016\u001a\u00020\u0017R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration$Builder;", "", "<init>", "()V", "prefersExternalBrowser", "", "Ljava/lang/Boolean;", "prefersDefaultBrowser", "fallbackCustomTabs", "", "", "headers", "", "sessionPackageName", "setOptions", "options", "setPrefersExternalBrowser", "(Ljava/lang/Boolean;)Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration$Builder;", "setPrefersDefaultBrowser", "setFallbackCustomTabs", "setHeaders", "setSessionPackageName", "build", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration;", "Companion", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C0090a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Boolean f6126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Boolean f6127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Set<String> f6128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Map<String, String> f6129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public String f6130e;

        /* JADX INFO: renamed from: Q4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BrowserConfiguration.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration$Builder$Companion;", "", "<init>", "()V", "KEY_PREFERS_EXTERNAL_BROWSER", "", "KEY_PREFERS_DEFAULT_BROWSER", "KEY_FALLBACK_CUSTOM_TABS", "KEY_HEADERS", "KEY_SESSION_PACKAGE_NAME", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class C0091a {
            private C0091a() {
            }

            public /* synthetic */ C0091a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new C0091a(null);
        }
    }

    public a(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Set<String> set, @Nullable Map<String, String> map, @Nullable String str) {
        this.f6121a = bool;
        this.f6122b = bool2;
        this.f6123c = set;
        this.f6124d = map;
        this.f6125e = str;
    }
}
