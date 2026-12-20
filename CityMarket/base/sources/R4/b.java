package R4;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p333v.q;

/* JADX INFO: compiled from: CustomTabsSessionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u001c\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0004J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0004J\u0010\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionManager;", "Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionProvider;", "cachedSessions", "", "", "Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionController;", "<init>", "(Ljava/util/Map;)V", "()V", "createSessionOptions", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsSessionOptions;", "options", "", "", "createSessionController", "context", "Landroid/content/Context;", "getSessionController", "packageName", "getSession", "Landroidx/browser/customtabs/CustomTabsSession;", "invalidateSession", "", "handleActivityChange", "activity", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, a> f6485a;

    public b() {
        this(new LinkedHashMap());
    }

    public b(@NotNull Map<String, a> cachedSessions) {
        Intrinsics.checkNotNullParameter(cachedSessions, "cachedSessions");
        this.f6485a = cachedSessions;
    }

    @Override // R4.c
    @Nullable
    public final q a(@Nullable String str) {
        a aVar;
        if (str == null || (aVar = this.f6485a.get(str)) == null) {
            return null;
        }
        return aVar.f6483d;
    }
}
