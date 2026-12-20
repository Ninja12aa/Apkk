package Q4;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomTabsSessionOptions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsSessionOptions;", "", "browser", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration;", "<init>", "(Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration;)V", "prefersDefaultBrowser", "", "fallbackCustomTabPackages", "", "", "(Ljava/lang/Boolean;Ljava/util/Set;)V", "getPrefersDefaultBrowser", "()Ljava/lang/Boolean;", "getFallbackCustomTabPackages", "()Ljava/util/Set;", "getAdditionalCustomTabs", "Lcom/droibit/android/customtabs/launcher/CustomTabsPackageProvider;", "context", "Landroid/content/Context;", "Builder", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Q4.a f6174a;

    /* JADX INFO: compiled from: CustomTabsSessionOptions.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fJ\u0015\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsSessionOptions$Builder;", "", "<init>", "()V", "prefersDefaultBrowser", "", "Ljava/lang/Boolean;", "fallbackCustomTabs", "", "", "setOptions", "options", "", "setPrefersDefaultBrowser", "prefersExternalBrowser", "(Ljava/lang/Boolean;)Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsSessionOptions$Builder;", "setFallbackCustomTabs", "build", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsSessionOptions;", "Companion", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Boolean f6175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Set<String> f6176b;

        /* JADX INFO: renamed from: Q4.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CustomTabsSessionOptions.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsSessionOptions$Builder$Companion;", "", "<init>", "()V", "KEY_PREFERS_DEFAULT_BROWSER", "", "KEY_FALLBACK_CUSTOM_TABS", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class C0096a {
            private C0096a() {
            }

            public /* synthetic */ C0096a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new C0096a(null);
        }
    }

    public f(@NotNull Q4.a browser) {
        Intrinsics.checkNotNullParameter(browser, "browser");
        this.f6174a = browser;
    }

    public f(@Nullable Boolean bool, @Nullable Set<String> set) {
        Q4.a.C0090a c0090a = new Q4.a.C0090a();
        c0090a.f6127b = bool;
        c0090a.f6128c = set;
        this(new Q4.a(c0090a.f6126a, bool, set, c0090a.f6129d, c0090a.f6130e));
    }
}
